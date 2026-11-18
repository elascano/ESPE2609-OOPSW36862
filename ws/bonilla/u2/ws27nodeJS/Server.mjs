import express from "express";
const app = express();
const port = 4004;

app.get('/', (req, res) => {
    res.send('Welcome to my server, Angel server');
});

app.listen(port, () => {
    console.log(`Angel's Server is running at http://127.0.0.1:${port}`);
});