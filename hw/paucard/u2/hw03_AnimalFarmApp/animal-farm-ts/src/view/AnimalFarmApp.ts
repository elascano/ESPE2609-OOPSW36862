import { Chicken } from "../model/Chicken";
import { Cow } from "../model/Cow";
import { FarmAnimal } from "../model/FarmAnimal";
import { Pig } from "../model/Pig";
import { Sheep } from "../model/Sheep";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
function main(): void {
  console.log("denis Farm Animal");
  console.log("=======================");

  // Nota: en JavaScript/TypeScript los meses van de 0 a 11.
  const farmAnimal: FarmAnimal = new FarmAnimal(1, "Holstein", new Date(), false);
  console.log("My Farm Animal is--->" + farmAnimal);

  const chicken = new Chicken(false, 10, 2, "palish", new Date(2022, 9, 10));
  console.log("chicken --->" + chicken);

  const cow = new Cow(true, 23.5, 3, "Holstein", new Date(2024, 11, 23), false);
  console.log("cow --->" + cow);

  const pig = new Pig(true, 30.23, 4, "Mangalitsa", new Date(2019, 10, 30), false);
  console.log("pig --->" + pig);

  const sheep = new Sheep(true, new Date(2025, 10, 24), 5, "Manchega", new Date(2024, 8, 27), true);
  console.log("sheep --->" + sheep);
}

main();
