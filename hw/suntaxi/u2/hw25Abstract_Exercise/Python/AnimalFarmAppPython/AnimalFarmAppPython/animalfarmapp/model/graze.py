from abc import ABC, abstractmethod

# @author Renata Olalla, Binary Bosses, @ESPE


class Graze(ABC):
    """Interface for animals that can graze in a given location."""

    @abstractmethod
    def graze(self, location: str) -> None:
        pass
