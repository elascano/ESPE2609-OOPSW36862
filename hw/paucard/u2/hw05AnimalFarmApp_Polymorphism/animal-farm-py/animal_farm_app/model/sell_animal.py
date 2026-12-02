"""
Interfaz para animales que se pueden vender.
@author Denis Paucar, Sabor Code, @ESPE
"""
from abc import ABC, abstractmethod


class SellAnimal(ABC):
    @abstractmethod
    def sell_animal(self, price: float) -> None:
        ...
