# @author Andrés Pachacama, ByteWorks, @ESPE


class Customer:

    def __init__(self, id: int, name: str, age: int, money_spent: float = 0.0):
        self.id = id
        self.name = name
        self.age = age
        self.money_spent = money_spent

    @staticmethod
    def from_dict(data: dict) -> "Customer":
        required = ["id", "name", "age"]
        missing = [field for field in required if data.get(field) is None]
        if missing:
            raise ValueError("Missing fields: " + ", ".join(missing))
        return Customer(int(data["id"]), str(data["name"]), int(data["age"]),
                        float(data.get("moneySpent", 0)))

    def to_dict(self) -> dict:
        return {
            "id": self.id,
            "name": self.name,
            "age": self.age,
            "moneySpent": self.money_spent,
        }

    def __str__(self) -> str:
        return (f"Customer{{id={self.id}, name={self.name}, age={self.age}, "
                f"moneySpent={self.money_spent}}}")
