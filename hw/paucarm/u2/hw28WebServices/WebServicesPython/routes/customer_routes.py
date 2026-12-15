# @author Paucar Matias, ByteWorks, @ESPE
from fastapi import APIRouter, HTTPException

from config.database import customer_collection
from models.customer import Customer, CustomerData

router = APIRouter()
WITHOUT_MONGO_ID = {"_id": 0}


@router.get("/customers")
def get_customers():
    return list(customer_collection.find({}, WITHOUT_MONGO_ID))


@router.get("/customers/{id}")
def get_customer(id: int):
    customer = customer_collection.find_one({"id": id}, WITHOUT_MONGO_ID)
    if customer is None:
        raise HTTPException(404, "Customer not found")
    return customer


@router.post("/customers", status_code=201)
def add_customer(customer: Customer):
    if customer_collection.find_one({"id": customer.id}):
        raise HTTPException(409, "There is already a customer with that id")
    customer_collection.insert_one(customer.model_dump())
    return customer


@router.put("/customers/{id}")
def update_customer(id: int, data: CustomerData):
    result = customer_collection.update_one({"id": id}, {"$set": data.model_dump()})
    if result.matched_count == 0:
        raise HTTPException(404, "Customer not found")
    return get_customer(id)


@router.delete("/customers/{id}")
def delete_customer(id: int):
    result = customer_collection.delete_one({"id": id})
    if result.deleted_count == 0:
        raise HTTPException(404, "Customer not found")
    return {"message": "Customer deleted"}
