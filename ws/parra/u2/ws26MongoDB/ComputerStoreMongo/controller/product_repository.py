# @author Carlos Parra, ByteWorks, @ESPE
import os
from typing import Optional

from pymongo import MongoClient
from pymongo.collection import Collection

from model.product import Product

DATABASE_NAME = "oop"
COLLECTION_NAME = "Product"


class ProductRepository:
    def __init__(self, uri: Optional[str] = None, collection: Optional[Collection] = None):
        if collection is not None:
            self._collection = collection
            return
        client = MongoClient(uri or os.environ["MONGODB_URI"], serverSelectionTimeoutMS=10000)
        client.admin.command("ping")
        print("System connected to MongoDB Database")
        self._collection = client[DATABASE_NAME][COLLECTION_NAME]

    def create(self, product: Product) -> bool:
        if self._collection.find_one({"id": product.id}) is not None:
            return False
        self._collection.insert_one(product.to_document())
        return True

    def read_all(self) -> list[Product]:
        return [Product.from_document(doc) for doc in self._collection.find().sort("id")]

    def read_by_id(self, id: int) -> Optional[Product]:
        doc = self._collection.find_one({"id": id})
        return Product.from_document(doc) if doc else None

    def update(self, product: Product) -> bool:
        result = self._collection.update_one({"id": product.id}, {"$set": product.to_document()})
        return result.matched_count > 0

    def delete(self, id: int) -> bool:
        return self._collection.delete_one({"id": id}).deleted_count > 0

    def find_low_stock(self, minimum: int) -> list[Product]:
        return [Product.from_document(doc) for doc in self._collection.find({"stock": {"$lt": minimum}})]
