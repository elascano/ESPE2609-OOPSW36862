# @author Andrés Pachacama, ByteWorks, @ESPE
from flask import Flask

from routes.customer_routes import customer_router

PORT = 3016

app = Flask(__name__)
app.register_blueprint(customer_router, url_prefix="/computerstore")


@app.get("/")
def home():
    return "Welcome to Andres Computers Store web service (Python)"


if __name__ == "__main__":
    print(f"Andres Computers Store Server is running on port -> {PORT}")
    app.run(port=PORT)
