import { Chicken, Cow, Food, Location, Pig, Sheep } from "../model";

/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class AnimalFarmApp {

    public static main(): void {

        // En JavaScript/TypeScript los meses de Date empiezan en 0 (0 = enero, 9 = octubre)
        let food: Food = new Food("corn");
        const location: Location = new Location("graze");
        const chicken: Chicken = new Chicken(false, 10, 2, "palish", new Date(2022, 9, 10));
        const cow: Cow = new Cow(true, 23.5, 3, "Holstein", new Date(2024, 11, 23), false);
        const pig: Pig = new Pig(true, 30.23, 4, "Mangalitsa", new Date(2019, 10, 30), false);
        const sheep: Sheep = new Sheep(true, new Date(2025, 10, 24), 5, "Manchega", new Date(2024, 8, 27), true);

        console.log("Francisco's Farm Animal");
        console.log("=======================");
        console.log("Chicken: ");
        console.log(chicken.toString());
        chicken.layAnEgg();
        chicken.feed(food, 3);
        chicken.sellAnimal(12.50);

        food = new Food("hay");
        console.log(".....................");
        console.log("Cow:");
        console.log(cow.toString());
        cow.feed(food, 2);
        cow.sendToGraze(location, new Date());
        cow.milk();
        cow.milk(23.4);
        cow.milk(14);
        cow.getLitersOfMilkPerWeek();

        food = new Food("corn");
        console.log(".....................");
        console.log("Pig:");
        console.log(pig.toString());
        pig.feed(food, 12);
        pig.showPigMeatCuts();
        pig.getWeightGainPerWeek(32);
        pig.sellAnimal(130.4);

        food = new Food("grass");
        console.log(".....................");
        console.log("Sheep:");
        console.log(sheep.toString());
        sheep.feed(food, 3);
        sheep.getLastSheering();
        sheep.sendToGraze(location, new Date());
        sheep.shearSheep();

    }
}

AnimalFarmApp.main();
