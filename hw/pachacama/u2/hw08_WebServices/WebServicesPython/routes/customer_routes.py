# @author Andrés Pachacama, ByteWorks, @ESPE
from flask import Blueprint, jsonify, request

from config.database import get_customer_collection
from models.customer import Customer

customer_router = Blueprint("customer_router", __name__)


def _clean(document: dict) -> dict:
    document["_id"] = str(document["_id"])
    return document


# Get all customers
@customer_router.get("/customers")
def get_customers():
    try:
        customers = [_clean(doc) for doc in get_customer_collection().find()]
        return jsonify(customers)
    except Exception as error:
        return jsonify({"message": str(error)}), 500


# Get one customer by id
@customer_router.get("/customers/<int:customer_id>")
def get_customer(customer_id: int):
    try:
        document = get_customer_collection().find_one({"id": customer_id})
        if document is None:
            return jsonify({"message": "Customer not found"}), 404
        return jsonify(_clean(document))
    except Exception as error:
        return jsonify({"message": str(error)}), 500


# Add a new customer
@customer_router.post("/customers")
def add_customer():
    try:
        customer = Customer.from_dict(request.get_json(silent=True) or {})
        document = customer.to_dict()
        get_customer_collection().insert_one(document)
        return jsonify(_clean(document)), 201
    except ValueError as error:
        return jsonify({"message": str(error)}), 400
    except Exception as error:
        return jsonify({"message": str(error)}), 500
