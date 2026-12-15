/**
 * Web server using Express
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
const express = require('express');

const app = express();
const port = 4016;

app.get('/', (req, res) => {
  res.send('Welcome to <b>Andres Computers Store</b> server');
});

app.get('/about', (req, res) => {
  res.json({
    store: 'Andres Computers Store',
    author: 'Andrés Pachacama',
    team: 'ByteWorks',
    university: 'ESPE'
  });
});

app.listen(port, () => {
  console.log(`Andres Computers Store server running at http://localhost:${port}/`);
});
