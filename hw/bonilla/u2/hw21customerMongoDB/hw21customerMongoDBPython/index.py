from flask import Flask
from routes.customer_routes import customer_bp

app = Flask(__name__)
port = 3004

app.register_blueprint(customer_bp, url_prefix="/computerstore")

if __name__ == "__main__":
    print(f"Angel Computer Store - port {port}")
    app.run(host="127.0.0.1", port=port)