package ec.edu.espe.animalfarmapp.view;

import ec.edu.espe.animalfarmapp.model.Chicken;
import ec.edu.espe.animalfarmapp.model.Cow;
import ec.edu.espe.animalfarmapp.model.Feed;
import ec.edu.espe.animalfarmapp.model.FarmAnimal;
import ec.edu.espe.animalfarmapp.model.Graze;
import ec.edu.espe.animalfarmapp.model.Pig;
import ec.edu.espe.animalfarmapp.model.Sheep;
import java.util.Date;

/**
 *
 * @author Renata Olalla, Binary Bosses, @ESPE
 */
public class AnimalFarmApp {

    public static void main(String[] args) {
        FarmAnimal farmAnimal;

        System.out.println("Renata's Farm App");
        System.out.println("=======================");

        farmAnimal = new Chicken(false, 10, 2, "palish", new Date(2022, 10, 10));
        System.out.println("chicken --->" + farmAnimal);
        System.out.println("chicken is a --->" + farmAnimal.getClass());
        System.out.println("chicken is a --->" + farmAnimal.getClass().getSimpleName());
        
        Chicken chicken = new Chicken(false, 10, 2, "palish", new Date(2022, 10, 10));
        System.out.println("chicken --->" + chicken);
        System.out.println("chicken is a --->" + chicken.getClass().getSimpleName());
        
        Cow cow = new Cow(true, 23.5F, 3, "Holstein", new Date(2024, 12, 23), false);
        System.out.println("cow --->" + cow);
        System.out.println("cow is a --->" + cow.getClass().getSimpleName());

        Pig pig = new Pig(true, 30.23F, 4, "Mangalitsa", new Date(2019, 11, 30), false);
        System.out.println("pig --->" + pig);
        System.out.println("pig is a --->" + pig.getClass().getSimpleName());

        Sheep sheep = new Sheep(true, new Date(2025, 11, 24), 5, "Manchega", new Date(2024, 9, 27), true);
        System.out.println("sheep --->" + sheep);
        System.out.println("sheep is a --->" + sheep.getClass().getSimpleName());

        chicken.layAnEgg();
        cow.milk();
        pig.showPigMeatCuts();
        sheep.shearSheep();

        System.out.println("=======================");
        System.out.println("Interfaces: Graze and Feed");

        Graze grazer = pig;
        grazer.graze("north meadow");
        grazer = sheep;
        grazer.graze("hill pasture");

        Feed feeder = pig;
        feeder.feed("corn", 2.5F);
        feeder = sheep;
        feeder.feed("hay", 1.2F);

        pig.wallow();
        System.out.println("pig weight in 4 weeks --->" + pig.calculateWeightAfterWeeks(80F, 4));
        System.out.println("sheep ready to shear --->" + sheep.isReadyToShear());
        sheep.growWool();
        System.out.println("sheep ready to shear --->" + sheep.isReadyToShear());
    }
}
