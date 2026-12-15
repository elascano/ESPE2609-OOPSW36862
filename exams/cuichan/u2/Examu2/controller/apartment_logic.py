import certifi
from pymongo import MongoClient
from model.apartment import Apartment


class ApartmentLogic:
    def __init__(self):
        uri = "mongodb+srv://CamiLess:admin1234@cluster0.sonwsbo.mongodb.net/?retryWrites=true&w=majority"
        self.client = MongoClient(uri, tlsCAFile=certifi.where())
        self.collection = self.client["acme_apartments_db"]["apartments"]

    def computeTotal(self, monthlyRent: float) -> float:
        return round(monthlyRent * 1.12, 2)

    def create(self, apartmentId: int, name: str, monthlyRent: float) -> bool:
        if self.findById(apartmentId) is not None:
            return False
        totalCost = self.computeTotal(monthlyRent)
        apartment = Apartment(apartmentId, name, monthlyRent, totalCost)
        self.collection.insert_one(apartment.toDict())
        return True

    def findById(self, apartmentId: int):
        data = self.collection.find_one({"id": apartmentId})
        if data is None:
            return None
        rent = float(data["rent"])
        return Apartment(int(data["id"]), data["name"], rent, self.computeTotal(rent))

    def delete(self, apartmentId: int) -> tuple:
        if self.collection.count_documents({}) >= 5:
            return False, "Cannot delete: at least 5 apartments exist in database."
        result = self.collection.delete_one({"id": apartmentId})
        if result.deleted_count > 0:
            return True, "Apartment deleted."
        return False, "Apartment not found."
