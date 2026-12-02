"""Equivalente a models/Customer.java: conexión a MongoDB y colección Customer."""
import os

from dotenv import load_dotenv
from pymongo import MongoClient

load_dotenv()

_uri = os.getenv("MONGODB_URI")
if not _uri:
    raise RuntimeError("Falta la variable MONGODB_URI en el archivo .env")

client = MongoClient(_uri)

customers = client["oop"]["Customer"]


def check_connection() -> None:
    """Hace ping a la base de datos 'admin'; lanza excepción si falla."""
    client["admin"].command("ping")
