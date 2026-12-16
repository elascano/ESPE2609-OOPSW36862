from config.database import customer_collection
from models.customer import CustomerCreate, CustomerUpdate

def get_all_customers():
    return list(customer_collection.find({}, {"_id": 0}))

def get_customer_by_id(customer_id: int):
    return customer_collection.find_one({"id": customer_id}, {"_id": 0})

def create_customer(customer: CustomerCreate):
    data = customer.model_dump()
    customer_collection.insert_one(data)
    data.pop("_id", None)
    return data

def update_customer(customer_id: int, customer: CustomerUpdate):
    update_data = {k: v for k, v in customer.model_dump().items() if v is not None}
    if not update_data:
        return False
    result = customer_collection.update_one({"id": customer_id}, {"$set": update_data})
    return result.matched_count > 0

def delete_customer(customer_id: int):
    result = customer_collection.delete_one({"id": customer_id})
    return result.deleted_count > 0