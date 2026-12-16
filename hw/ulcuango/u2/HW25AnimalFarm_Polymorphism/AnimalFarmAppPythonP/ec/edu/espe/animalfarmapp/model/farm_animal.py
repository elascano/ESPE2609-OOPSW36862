from abc import ABC, abstractmethod
from datetime import datetime
from ec.edu.espe.animalfarmapp.model.food import Food

class FarmAnimal(ABC):
    def __init__(self, id: int, breed: str, born_on_date: datetime, is_meat: bool):
        self.__id = id
        self.__breed = breed
        self.__born_on_date = born_on_date
        self.__is_meat = is_meat

    @abstractmethod
    def feed(self, food: Food, amount: int):
        pass

    def get_age_in_months(self) -> int:
        return 0

    def get_id(self) -> int:
        return self.__id

    def set_id(self, id: int):
        self.__id = id

    def get_breed(self) -> str:
        return self.__breed

    def set_breed(self, breed: str):
        self.__breed = breed

    def get_born_on_date(self) -> datetime:
        return self.__born_on_date

    def set_born_on_date(self, born_on_date: datetime):
        self.__born_on_date = born_on_date

    def is_is_meat(self) -> bool:
        return self.__is_meat

    def set_is_meat(self, is_meat: bool):
        self.__is_meat = is_meat

    def __str__(self) -> str:
        d = self.__born_on_date
        return (
            f"FarmAnimal{{id={self.__id}, breed={self.__breed}, "
            f"is meat={str(self.__is_meat).lower()}, "
            f"bornOnDate={d.day} / {d.month} / {d.year}}}, "
        )