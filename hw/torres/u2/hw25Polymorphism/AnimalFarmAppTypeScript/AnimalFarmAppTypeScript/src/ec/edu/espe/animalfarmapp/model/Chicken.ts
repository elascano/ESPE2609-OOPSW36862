import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { SellAnimal } from "./SellAnimal";

/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class Chicken extends FarmAnimal implements SellAnimal {

    private isMolting: boolean;
    private numberOfLaidEggsPerWeek: number;

    /**
     * feed the chickens with pounds of corn
     *
     * @param food this is corn
     * @param amount this is in pound
     */
    public override feed(food: Food, amount: number): void {
        console.log("feeding a chicken with " + amount + " pound of " + food);
    }

    public sellAnimal(price: number): void {
        console.log("sold the chicken in " + price + " dollars.");
    }

    public layAnEgg(): void {
        this.numberOfLaidEggsPerWeek++;
        console.log("chicken is laying an egg");
    }

    constructor(isMolting: boolean, numberOfLaidEggsPerWeek: number, id: number, breed: string, bornOnDate: Date) {
        super(id, breed, bornOnDate, isMolting);
        this.isMolting = isMolting;
        this.numberOfLaidEggsPerWeek = numberOfLaidEggsPerWeek;
    }

    public override toString(): string {
        return "Chicken{" + super.toString() + "isMolting=" + this.isMolting + ", numberOfLaidEggsPerWeek=" + this.numberOfLaidEggsPerWeek + "}";
    }

    /**
     * @return the isMolting
     */
    public isIsMolting(): boolean {
        return this.isMolting;
    }

    /**
     * @param isMolting the isMolting to set
     */
    public setIsMolting(isMolting: boolean): void {
        this.isMolting = isMolting;
    }

    /**
     * @return the numberOfLaidEggsPerWeek
     */
    public getNumberOfLaidEggsPerWeek(): number {
        return this.numberOfLaidEggsPerWeek;
    }

    /**
     * @param numberOfLaidEggsPerWeek the numberOfLaidEggsPerWeek to set
     */
    public setNumberOfLaidEggsPerWeek(numberOfLaidEggsPerWeek: number): void {
        this.numberOfLaidEggsPerWeek = numberOfLaidEggsPerWeek;
    }
}
