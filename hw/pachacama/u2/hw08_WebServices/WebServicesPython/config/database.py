# @author Andrés Pachacama, ByteWorks, @ESPE
import os

from dotenv import load_dotenv
from pymongo import MongoClient

load_dotenv()

DATABASE_NAME = "oop"
COLLECTION_NAME = "Customer"

_client = None


def get_customer_collection():
    global _client
    if _client is None:
        uri = os.getenv("MONGODB_URI")
        if not uri:
            raise RuntimeError("MONGODB_URI is missing. Create a .env file (see .env.example)")
        _client = MongoClient(uri)
        _client.admin.command("ping")
        print("System connected to MongoDB Database")
    return _client[DATABASE_NAME][COLLECTION_NAME]
