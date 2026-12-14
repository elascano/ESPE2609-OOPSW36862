class Apartment:
    def __init__(self, apartmentId: int, name: str, monthlyRent: float, totalCost: float = 0.0):
        self.__id = apartmentId
        self.__name = name
        self.__rent = monthlyRent
        self.__totalCost = totalCost

    def getId(self) -> int:
        return self.__id

    def getName(self) -> str:
        return self.__name

    def getRent(self) -> float:
        return self.__rent

    def getTotalCost(self) -> float:
        return self.__totalCost

    def toDict(self) -> dict:
        return {
            "id": self.__id,
            "name": self.__name,
            "rent": self.__rent,
            "totalCost": self.__totalCost,
        }
