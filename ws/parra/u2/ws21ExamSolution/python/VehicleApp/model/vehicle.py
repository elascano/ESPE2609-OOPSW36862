# @author Carlos Parra, ByteWorks, @ESPE
from typing import Any


class Vehicle:
    def __init__(self, id: int, brand: str, model: str, year: int):
        self._id = id
        self._brand = brand
        self._model = model
        self._year = year

    @property
    def id(self) -> int:
        return self._id

    @property
    def brand(self) -> str:
        return self._brand

    @brand.setter
    def brand(self, brand: str) -> None:
        self._brand = brand

    @property
    def model(self) -> str:
        return self._model

    @model.setter
    def model(self, model: str) -> None:
        self._model = model

    @property
    def year(self) -> int:
        return self._year

    @year.setter
    def year(self, year: int) -> None:
        self._year = year

    def to_dict(self) -> dict[str, Any]:
        return {"id": self._id, "brand": self._brand, "model": self._model, "year": self._year}

    @staticmethod
    def from_dict(data: dict[str, Any]) -> "Vehicle":
        return Vehicle(data["id"], data["brand"], data["model"], data["year"])

    def __str__(self) -> str:
        return f"ID: {self._id} | Brand: {self._brand} | Model: {self._model} | Year: {self._year}"
