"""Equivalente a routes/CustomerRoutes.java."""
from bson import json_util
from fastapi import APIRouter, Response

from models.customer import customers

router = APIRouter(prefix="/computerstore")


@router.get("/customers")
def get_customers() -> Response:
    docs = list(customers.find())
    return Response(content=json_util.dumps(docs), media_type="application/json")


# Buscar cliente por ID
@router.get("/customer/{id}")
def get_customer_by_id(id: int) -> Response:
    customer = customers.find_one({"id": id})

    if customer is None:
        return Response(
            content='{"message":"Customer not found"}',
            status_code=404,
            media_type="application/json",
        )

    return Response(content=json_util.dumps(customer), media_type="application/json")
