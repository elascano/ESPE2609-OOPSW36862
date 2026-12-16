from pymongo import MongoClient

MONGO_URI = "mongodb+srv://<usuario>:<password>@cluster0.mongodb.net/oop?retryWrites=true&w=majority"
client = MongoClient(MONGO_URI)
db = client["oop"]
customer_collection = db["customers"]