# @author Carlos Parra, ByteWorks, @ESPE
from dataclasses import dataclass
from typing import Any, Optional


@dataclass
class Product:
    id: int
    name: str
    brand: str
    price: float
    stock: int
    object_id: Optional[str] = None

    @staticmethod
    def from_document(doc: dict[str, Any]) -> "Product":
        return Product(
            id=doc.get("id"),
            name=doc.get("name"),
            brand=doc.get("brand"),
            price=doc.get("price"),
            stock=doc.get("stock"),
            object_id=str(doc["_id"]) if "_id" in doc else None,
        )

    def to_document(self) -> dict[str, Any]:
        return {
            "id": self.id,
            "name": self.name,
            "brand": self.brand,
            "price": self.price,
            "stock": self.stock,
        }

    def __str__(self) -> str:
        return (f"Product{{id={self.id}, name={self.name}, brand={self.brand}, "
                f"price={self.price}, stock={self.stock}}}")
