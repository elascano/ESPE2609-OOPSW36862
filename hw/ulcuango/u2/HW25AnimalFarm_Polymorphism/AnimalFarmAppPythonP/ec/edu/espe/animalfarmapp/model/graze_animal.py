from abc import ABC, abstractmethod
from datetime import datetime
from ec.edu.espe.animalfarmapp.model.location import Location

class GrazeAnimal(ABC):
    @abstractmethod
    def send_to_graze(self, location: Location, date: datetime):
        pass