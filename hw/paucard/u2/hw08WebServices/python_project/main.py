"""Equivalente a routes/Index.java (punto de entrada)."""
import uvicorn
from fastapi import FastAPI

from models import customer
from routes.customer_routes import router as customer_router

customer.check_connection()
print("Connected to MongoDB")

app = FastAPI()
app.include_router(customer_router)

if __name__ == "__main__":
    print("Python Server running on port 3001")
    uvicorn.run(app, host="0.0.0.0", port=3001)
