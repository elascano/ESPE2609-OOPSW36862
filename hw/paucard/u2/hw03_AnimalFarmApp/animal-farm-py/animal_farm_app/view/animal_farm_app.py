"""
@author Denis Paucar, Sabor Code, @ESPE

Ejecutar desde la carpeta animal-farm-py:
    python -m animal_farm_app.view.animal_farm_app
"""
from datetime import date

from animal_farm_app.model import Chicken, Cow, FarmAnimal, Pig, Sheep


def main() -> None:
    print("denis Farm Animal")
    print("=======================")

    farm_animal = FarmAnimal(1, "Holstein", date.today(), False)
    print("My Farm Animal is--->" + str(farm_animal))

    chicken = Chicken(False, 10, 2, "palish", date(2022, 10, 10))
    print("chicken --->" + str(chicken))

    cow = Cow(True, 23.5, 3, "Holstein", date(2024, 12, 23), False)
    print("cow --->" + str(cow))

    pig = Pig(True, 30.23, 4, "Mangalitsa", date(2019, 11, 30), False)
    print("pig --->" + str(pig))

    sheep = Sheep(True, date(2025, 11, 24), 5, "Manchega", date(2024, 9, 27), True)
    print("sheep --->" + str(sheep))


if __name__ == "__main__":
    main()
