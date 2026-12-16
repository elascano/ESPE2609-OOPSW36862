from model.energy_drink_repository import EnergyDrinkRepository
from controller.energy_drink_controller import EnergyDrinkController
from view.frm_find_energy_drink import FrmFindEnergyDrink


def main() -> None:
    repository = EnergyDrinkRepository("energy_drinks.json")
    controller = EnergyDrinkController(repository)
    app = FrmFindEnergyDrink(controller)
    app.run()


if __name__ == "__main__":
    main()