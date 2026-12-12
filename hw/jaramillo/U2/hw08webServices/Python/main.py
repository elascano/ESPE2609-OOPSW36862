from fastapi import FastAPI, HTTPException
import uvicorn
from database import customers_collection

app = FastAPI()

@app.get("/computerstore/customers")
def get_all_customers():
    customers = []
    for doc in customers_collection.find():
        doc["_id"] = str(doc["_id"])
        customers.append(doc)
    return customers

@app.get("/computerstore/customer/{customer_id}")
def get_customer_by_id(customer_id: int):
    customer = customers_collection.find_one({"id": customer_id})
    if not customer:
        raise HTTPException(status_code=404, detail="Customer not found")
    customer["_id"] = str(customer["_id"])
    return customer

if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=3002)