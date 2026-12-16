from flask import Flask

app = Flask(__name__)

@app.route("/")
def inicio():
    return "Welcome to Josselyn server!!"

print("Josselyn Server is running at http://127.0.0.1:4023")

app.run(port=4023)