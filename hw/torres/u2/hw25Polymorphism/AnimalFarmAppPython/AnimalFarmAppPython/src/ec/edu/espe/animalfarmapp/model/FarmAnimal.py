from abc import ABC, abstractmethod
from datetime import date

from ec.edu.espe.animalfarmapp.model.Food import Food


class FarmAnimal(ABC):
    """
    @author Ostin Torres, CodeLex,@ESPE
    """

    def __init__(self, id: int, breed: str, born_on_date: date, is_meat: bool):
        self._id = id
        self._breed = breed
        self._born_on_date = born_on_date
        self._is_meat = is_meat

    @abstractmethod
    def feed(self, food: Food, amount: int) -> None:
        """
        feed the animal with an amount of food

        :param food: the type of food per type of animal
        :param amount:
        """
        pass

    def get_age_in_months(self) -> int:
        #
        return 0

    def __str__(self) -> str:
        return ("FarmAnimal{" + "id=" + str(self.id) + ", breed=" + self.breed
                + ", is meat=" + str(self.is_meat).lower()
                + ", bornOnDate=" + str(self.born_on_date.day) + " / "
                + str(self.born_on_date.month) + " / " + str(self.born_on_date.year)
                + "}, ")

    @property
    def id(self) -> int:
        """the id"""
        return self._id

    @id.setter
    def id(self, id: int) -> None:
        self._id = id

    @property
    def breed(self) -> str:
        """the breed"""
        return self._breed

    @breed.setter
    def breed(self, breed: str) -> None:
        self._breed = breed

    @property
    def born_on_date(self) -> date:
        """the bornOnDate"""
        return self._born_on_date

    @born_on_date.setter
    def born_on_date(self, born_on_date: date) -> None:
        self._born_on_date = born_on_date

    @property
    def is_meat(self) -> bool:
        """the isMeat"""
        return self._is_meat

    @is_meat.setter
    def is_meat(self, is_meat: bool) -> None:
        self._is_meat = is_meat
