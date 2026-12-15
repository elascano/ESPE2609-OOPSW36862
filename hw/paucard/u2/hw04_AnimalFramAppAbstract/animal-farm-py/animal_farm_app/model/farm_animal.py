"""
@author Denis Paucar, Sabor Code, @ESPE
"""
from abc import ABC
from datetime import date


def format_bool(value: bool) -> str:
    """Devuelve 'true' / 'false' en minúsculas (como imprimía Java)."""
    return str(value).lower()


def format_date(value: date) -> str:
    """Formatea una fecha como 'día / mes / año'."""
    return f"{value.day} / {value.month} / {value.year}"


class FarmAnimal(ABC):
    """Clase abstracta: no se puede instanciar directamente, solo a través de sus subclases."""

    def __init__(self, id: int, breed: str, born_on_date: date, is_meat: bool):
        # En Java, una clase `abstract` no se puede instanciar aunque no tenga métodos
        # abstractos. En Python, ABC solo lo impide si hay @abstractmethod, así que se valida aquí.
        if type(self) is FarmAnimal:
            raise TypeError("FarmAnimal es abstracta y no se puede instanciar directamente")
        self._id = id
        self._breed = breed
        self._born_on_date = born_on_date
        self._is_meat = is_meat

    def __str__(self) -> str:
        return (
            f"FarmAnimal{{id={self._id}, breed={self._breed}, "
            f"is meat={format_bool(self._is_meat)}, "
            f"bornOnDate={format_date(self._born_on_date)}}}, "
        )

    @property
    def id(self) -> int:
        return self._id

    @id.setter
    def id(self, value: int) -> None:
        self._id = value

    @property
    def breed(self) -> str:
        return self._breed

    @breed.setter
    def breed(self, value: str) -> None:
        self._breed = value

    @property
    def born_on_date(self) -> date:
        return self._born_on_date

    @born_on_date.setter
    def born_on_date(self, value: date) -> None:
        self._born_on_date = value

    @property
    def is_meat(self) -> bool:
        return self._is_meat

    @is_meat.setter
    def is_meat(self, value: bool) -> None:
        self._is_meat = value
