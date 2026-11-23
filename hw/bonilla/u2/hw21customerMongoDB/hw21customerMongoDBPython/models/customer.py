from pymongo import MongoClient

client = MongoClient(
    "mongodb+srv://alejandrobonilla2172006_db_user:k0qINzUHB6Csekfa@cluster0.kfddoo2.mongodb.net/"
)

db = client["oop"]
customer_collection = db["Customer"]