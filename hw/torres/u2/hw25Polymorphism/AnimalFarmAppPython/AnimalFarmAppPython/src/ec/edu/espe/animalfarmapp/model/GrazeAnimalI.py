from abc import ABC, abstractmethod
from datetime import datetime

from ec.edu.espe.animalfarmapp.model.Location import Location


class GrazeAnimalI(ABC):
    """
    Interface (Python no tiene "interface": se usa una clase abstracta).

    @author Ostin Torres, CodeLex,@ESPE
    """

    @abstractmethod
    def send_to_graze(self, location: Location, date: datetime) -> None:
        pass
