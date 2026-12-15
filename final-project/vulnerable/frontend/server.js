// Static file server. Only serves the listed files.
const http = require('node:http');
const fs = require('node:fs');
const path = require('node:path');

const site = path.join(__dirname, 'site');
const files = new Map([
  ['/', ['index.html', 'text/html; charset=utf-8']],
  ['/app.js', ['app.js', 'text/javascript; charset=utf-8']],
]);

http.createServer((request, response) => {
  const file = files.get(request.url.split('?')[0]);
  if (!file) {
    response.writeHead(404).end();
    return;
  }
  response.writeHead(200, { 'Content-Type': file[1] });
  fs.createReadStream(path.join(site, file[0])).pipe(response);
}).listen(3000);
