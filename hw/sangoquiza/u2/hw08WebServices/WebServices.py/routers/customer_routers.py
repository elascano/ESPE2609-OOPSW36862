from fastapi import APIRouter, HTTPException
from pymongo import MongoClient
from typing import List
from models.customer import Customer

router = APIRouter()

client = MongoClient("mongodb+srv://dasangoquiza1_db_user:PZtLpCtxccVdj9xP@cluster0.fausufe.mongodb.net/oop")
db = client["oop"]
customers_collection = db["Customers"]

@router.get("/customers", response_model=List[Customer])
def get_customers():
    try:
        customers = list(customers_collection.find({}, {"_id": 0}))
        return customers
    except Exception as err:
        raise HTTPException(status_code=500, detail=str(err))