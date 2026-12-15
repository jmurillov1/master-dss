// Stands in for a company's internal network. Fictitious data, no published ports.
const { createServer } = require('node:http');

const PAGES = {
  '/receipts/1001': 'Comprobante 1001 (ficticio): pago de 25.00',
  '/admin/secrets': 'SECRETO INTERNO (ficticio): solo para la red interna',
};

createServer((request, response) => {
  const body = PAGES[request.url];
  response.writeHead(body ? 200 : 404, { 'Content-Type': 'text/plain; charset=utf-8' });
  response.end(body || 'No existe');
}).listen(8000);
