import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { SellAnimal } from "./SellAnimal";

/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class Pig extends FarmAnimal implements SellAnimal {

    private isWallowing: boolean;
    private weightGainPerWeek: number;

    public showPigMeatCuts(): void {
        const meatCuts: string[] = ["head", "cheek", "picnic", "clear plate", "boston shoulder", "back fat", "loin", "ribs", "bacon", "leg", "ham", "hock"];
        console.log("Avalaible cuts for the pig" + "[" + meatCuts.join(", ") + "]");
    }

    public override feed(food: Food, amount: number): void {
        console.log("feeding the pig with " + amount + " kg of " + food);
    }

    public sellAnimal(price: number): void {
        console.log("sold the pig in " + price + " dollars.");
    }

    public override toString(): string {
        return "Pig{" + super.toString() + "isWallowing=" + this.isWallowing + ", weightGainPerWeek=" + this.weightGainPerWeek + "}";
    }

    constructor(isWallowing: boolean, weightGainPerWeek: number, id: number, breed: string, bornOnDate: Date, isMeat: boolean) {
        super(id, breed, bornOnDate, isMeat);
        this.isWallowing = isWallowing;
        this.weightGainPerWeek = weightGainPerWeek;
    }

    /**
     * @return the isWallowing
     */
    public isIsWallowing(): boolean {
        return this.isWallowing;
    }

    /**
     * @param isWallowing the isWallowing to set
     */
    public setIsWallowing(isWallowing: boolean): void {
        this.isWallowing = isWallowing;
    }

    /**
     */
    public getWeightGainPerWeek(weightGain: number): void {
        console.log("the pig has gained " + weightGain + " kg of weight");
    }

    /**
     * @param weightGainPerWeek the weightGainPerWeek to set
     */
    public setWeightGainPerWeek(weightGainPerWeek: number): void {
        this.weightGainPerWeek = weightGainPerWeek;
    }
}
