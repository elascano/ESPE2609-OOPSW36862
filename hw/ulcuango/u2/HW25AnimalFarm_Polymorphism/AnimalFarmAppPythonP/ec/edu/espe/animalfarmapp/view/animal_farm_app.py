from datetime import datetime
from ec.edu.espe.animalfarmapp.model.food import Food
from ec.edu.espe.animalfarmapp.model.location import Location
from ec.edu.espe.animalfarmapp.model.chicken import Chicken
from ec.edu.espe.animalfarmapp.model.cow import Cow
from ec.edu.espe.animalfarmapp.model.pig import Pig
from ec.edu.espe.animalfarmapp.model.sheep import Sheep

class AnimalFarmApp:
    @staticmethod
    def main():
        food = Food("corn")
        location = Location("graze")
        chicken = Chicken(False, 10, 2, "palish", datetime(2022, 10, 10))
        cow = Cow(True, 23.5, 3, "Holstein", datetime(2024, 12, 23), False)
        pig = Pig(True, 30.23, 4, "Mangalitsa", datetime(2019, 11, 30), False)
        sheep = Sheep(True, datetime(2025, 11, 24), 5, "Manchega", datetime(2024, 9, 27), True)

        print("Josselyn's Farm Animal")
        print("=======================")
        print("============")
        print("Chicken: ")
        print(chicken)
        chicken.lay_an_egg()
        chicken.feed(food, 3)
        chicken.sell_animal(12.50)

        food = Food("hay")
        print("============")
        print("Cow:")
        print(cow)
        cow.feed(food, 2)
        cow.send_to_graze(location, datetime.now())
        cow.milk()
        cow.milk(23.4)
        cow.milk(14)
        cow.get_liters_of_milk_per_week()

        food = Food("corn")
        print("============")
        print("Pig:")
        print(pig)
        pig.feed(food, 12)
        pig.show_pig_meat_cuts()
        pig.get_weight_gain_per_week(32)
        pig.sell_animal(130.4)

        food = Food("grass")
        print("============")
        print("Sheep:")
        print(sheep)
        sheep.feed(food, 3)
        sheep.get_last_sheering()
        sheep.send_to_graze(location, datetime.now())
        sheep.shear_sheep()

if __name__ == "__main__":
    AnimalFarmApp.main()