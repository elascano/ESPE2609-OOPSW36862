// Optional: tiny static server (no dependencies).  npm start  ->  http://localhost:5173
const http = require("http");
const fs = require("fs");
const path = require("path");

const types = { ".html": "text/html", ".js": "text/javascript", ".css": "text/css", ".map": "application/json" };
http.createServer((req, res) => {
    const url = req.url.split("?")[0];
    const file = path.join(__dirname, url === "/" ? "index.html" : path.normalize(url));
    if (!file.startsWith(__dirname) || !fs.existsSync(file) || fs.statSync(file).isDirectory()) {
        res.writeHead(404).end("Not found");
        return;
    }
    res.writeHead(200, { "Content-Type": types[path.extname(file)] || "application/octet-stream" });
    fs.createReadStream(file).pipe(res);
}).listen(5173, () => console.log("Contacts Book: http://localhost:5173"));
