from pymongo import MongoClient
from model.product import Product


class ProductDAO:
    def __init__(self):
        self.uri = "mongodb+srv://armasguanodemian_db_user:08032200gB.@cluster0.qsrhldc.mongodb.net/?retryWrites=true&w=majority"
        self.client = MongoClient(self.uri)
        self.db = self.client["acme_db"]
        self.collection = self.db["products"]

    def insert_product(self, product):
        data = {
            "id": product.id,
            "name": product.name,
            "price": product.price,
            "stock": product.stock,
            "totalValue": product.total_value
        }
        self.collection.insert_one(data)

    def get_all_products(self):
        products_list = []
        cursor = self.collection.find()
        for doc in cursor:
            p_id = doc.get("id", "")
            name = doc.get("name", "")
            price = float(doc.get("price", 0.0))
            stock = int(doc.get("stock", 0))
            p = Product(p_id, name, price, stock)
            products_list.append(p)
        return products_list
