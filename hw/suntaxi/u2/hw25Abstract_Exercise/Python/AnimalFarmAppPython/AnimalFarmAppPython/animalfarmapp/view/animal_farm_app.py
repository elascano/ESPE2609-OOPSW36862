from datetime import date
from animalfarmapp.model import FarmAnimal, Chicken, Cow, Pig, Sheep, Graze, Feed

# @author Renata Olalla, Binary Bosses, @ESPE


def main():
    print("Renata's Farm App")
    print("=======================")

    farm_animal: FarmAnimal = Chicken(False, 10, 2, "palish", date(2022, 10, 10))
    print("chicken --->" + str(farm_animal))
    print("chicken is a --->" + str(type(farm_animal)))        # getClass()
    print("chicken is a --->" + type(farm_animal).__name__)    # getClass().getSimpleName()

    chicken = Chicken(False, 10, 2, "palish", date(2022, 10, 10))
    print("chicken --->" + str(chicken))
    print("chicken is a --->" + type(chicken).__name__)

    cow = Cow(True, 23.5, 3, "Holstein", date(2024, 12, 23), False)
    print("cow --->" + str(cow))
    print("cow is a --->" + type(cow).__name__)

    pig = Pig(True, 30.23, 4, "Mangalitsa", date(2019, 11, 30), False)
    print("pig --->" + str(pig))
    print("pig is a --->" + type(pig).__name__)

    sheep = Sheep(True, date(2025, 11, 24), 5, "Manchega", date(2024, 9, 27), True)
    print("sheep --->" + str(sheep))
    print("sheep is a --->" + type(sheep).__name__)

    chicken.lay_an_egg()
    cow.milk()
    pig.show_pig_meat_cuts()
    sheep.shear_sheep()

    print("=======================")
    print("Interfaces: Graze and Feed")

    grazer: Graze = pig
    grazer.graze("north meadow")
    grazer = sheep
    grazer.graze("hill pasture")

    feeder: Feed = pig
    feeder.feed("corn", 2.5)
    feeder = sheep
    feeder.feed("hay", 1.2)

    pig.wallow()
    print("pig weight in 4 weeks --->" + str(pig.calculate_weight_after_weeks(80, 4)))
    print("sheep ready to shear --->" + str(sheep.is_ready_to_shear()))
    sheep.grow_wool()
    print("sheep ready to shear --->" + str(sheep.is_ready_to_shear()))


if __name__ == "__main__":
    main()
