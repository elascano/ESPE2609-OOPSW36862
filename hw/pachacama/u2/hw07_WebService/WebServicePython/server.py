# Web server using Flask
# @author Andrés Pachacama, ByteWorks, @ESPE
from flask import Flask, jsonify

app = Flask(__name__)
PORT = 4016


@app.route("/")
def home():
    return "Welcome to <b>Andres Computers Store</b> server"


@app.route("/about")
def about():
    return jsonify({
        "store": "Andres Computers Store",
        "author": "Andrés Pachacama",
        "team": "ByteWorks",
        "university": "ESPE"
    })


if __name__ == "__main__":
    print(f"Andres Computers Store server running at http://localhost:{PORT}/")
    app.run(port=PORT)
