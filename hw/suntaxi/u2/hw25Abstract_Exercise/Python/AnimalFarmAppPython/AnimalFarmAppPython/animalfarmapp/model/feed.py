from abc import ABC, abstractmethod

# @author Renata Olalla, Binary Bosses, @ESPE


class Feed(ABC):
    """Interface for animals that can be fed by the farmer."""

    @abstractmethod
    def feed(self, food: str, kilograms: float) -> None:
        pass
