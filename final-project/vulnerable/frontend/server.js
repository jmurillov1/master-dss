// Static file server. Only serves the listed files.
// In the bank it also forwards the few requests the lab needs, to both APIs.
const http = require('node:http');
const fs = require('node:fs');
const path = require('node:path');

const site = path.join(__dirname, 'site');
const files = new Map([
  ['/', ['index.html', 'text/html; charset=utf-8']],
  ['/app.js', ['app.js', 'text/javascript; charset=utf-8']],
]);

// Only the bank image has the lab page
const hasLab = fs.existsSync(path.join(site, 'lab.html'));
if (hasLab) {
  files.set('/lab.html', ['lab.html', 'text/html; charset=utf-8']);
  files.set('/lab.js', ['lab.js', 'text/javascript; charset=utf-8']);
}

// Closed list: it is not a general proxy. Same origin for the browser, so the lab
// can sign the fictitious victim in to the fixed API, which has no CORS rules.
const LAB_ROUTE = /^\/lab-api\/(vulnerable|fixed)(\/login|\/api\/csrf|\/api\/me|\/api\/accounts\/2|\/api\/receipts\/import)$/;

function forward(request, response, version, apiPath) {
  const headers = {};
  for (const name of ['cookie', 'content-type', 'content-length', 'x-csrf-token']) {
    if (request.headers[name]) headers[name] = request.headers[name];
  }
  const options = { host: `api-${version}`, port: 8080, path: apiPath, method: request.method, headers };
  const upstream = http.request(options, (answer) => {
    response.writeHead(answer.statusCode, answer.headers);
    answer.pipe(response);
  });
  upstream.on('error', () => response.writeHead(502).end());
  request.pipe(upstream);
}

http.createServer((request, response) => {
  const route = hasLab && LAB_ROUTE.exec(request.url);
  if (route) {
    forward(request, response, route[1], route[2]);
    return;
  }
  const file = files.get(request.url.split('?')[0]);
  if (!file) {
    response.writeHead(404).end();
    return;
  }
  response.writeHead(200, { 'Content-Type': file[1] });
  fs.createReadStream(path.join(site, file[0])).pipe(response);
}).listen(3000);
