import express from "express";
const  app = express();
const port =4016;

app.get('/', (req, res) =>{
    res.send('Welcome to my Andres Server!');
});
app.listen(port,()=>{
    console.log(`Andres server is running at http://127.0.0.1:${port}/`);
});


