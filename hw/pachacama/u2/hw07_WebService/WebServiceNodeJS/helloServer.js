/**
 * HelloServer using the built-in http module of Node.js
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
const http = require('node:http');

const hostname = '127.0.0.1';
const port = 5016;

const server = http.createServer((req, res) => {
  res.statusCode = 200;
  res.setHeader('Content-Type', 'text/html; charset=utf-8');
  res.end('Hello, <b>Web Developers!</b> from <i>Andrés Pachacama</i> - ByteWorks');
});

server.listen(port, hostname, () => {
  console.log(`Andres's Hello Server running at http://${hostname}:${port}/`);
});
