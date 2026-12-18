from abc import ABC, abstractmethod


class SellAnimal(ABC):
    """
    Interface (Python no tiene "interface": se usa una clase abstracta).

    @author Ostin Torres, CodeLex,@ESPE
    """

    @abstractmethod
    def sell_animal(self, price: float) -> None:
        pass
