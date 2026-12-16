from typing import Optional
from model.energy_drink import EnergyDrink
from model.energy_drink_repository import EnergyDrinkRepository


class EnergyDrinkController:
    def __init__(self, repository: EnergyDrinkRepository):
        self.__repository = repository

    def calculate_final_price(self, base_price: float) -> float:
        tax_rate = 0.15
        return round(base_price * (1 + tax_rate), 2)

    def find_energy_drink_by_id(self, id: int) -> Optional[EnergyDrink]:
        drink = self.__repository.find_by_id(id)
        if drink is not None:
            computed_price = self.calculate_final_price(drink.get_base_price())
            drink.set_final_price(computed_price)
        return drink