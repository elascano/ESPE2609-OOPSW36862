"""
@author Denis Paucar, Sabor Code, @ESPE
"""


class Food:
    def __init__(self, description: str):
        self._description = description

    def __str__(self) -> str:
        return self._description

    @property
    def description(self) -> str:
        return self._description

    @description.setter
    def description(self, value: str) -> None:
        self._description = value
