from fastapi import APIRouter, HTTPException
from models.customer import CustomerCreate, CustomerUpdate
from services import customerService

router = APIRouter(prefix="/computerstore/customers", tags=["Customers"])

@router.get("/")
def read_customers():
    return customerService.get_all_customers()

@router.get("/{customer_id}")
def read_customer(customer_id: int):
    customer = customerService.get_customer_by_id(customer_id)
    if not customer:
        raise HTTPException(status_code=404, detail="Customer not found")
    return customer

@router.post("/")
def add_customer(customer: CustomerCreate):
    return customerService.create_customer(customer)

@router.put("/{customer_id}")
def edit_customer(customer_id: int, customer: CustomerUpdate):
    if not customerService.update_customer(customer_id, customer):
        raise HTTPException(status_code=404, detail="Customer not found")
    return {"message": "Customer updated by Josselyn Ulcuango, CodeLex, @ESPE"}

@router.delete("/{customer_id}")
def remove_customer(customer_id: int):
    if not customerService.delete_customer(customer_id):
        raise HTTPException(status_code=404, detail="Customer not found")
    return {"message": "Customer deleted by Josselyn Ulcuango, CodeLex, @ESPE"}