import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { GrazeAnimalI } from "./GrazeAnimalI";
import { Location } from "./Location";

/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class Sheep extends FarmAnimal implements GrazeAnimalI {

    private isSheared: boolean;
    private lastSheering: Date;

    public shearSheep(): void {
        console.log("Sheep is sheared");
    }

    public override feed(food: Food, amount: number): void {
        console.log("feeding the sheep with " + amount + " kg of " + food);
    }

    public sendToGraze(location: Location, date: Date): void {
        console.log("send the sheep to " + location + " at " + date.getHours() + " : " + date.getMinutes());
    }

    public override toString(): string {
        return "Sheep{" + super.toString() + "isSheared=" + this.isSheared + ", lastSheering=" + this.lastSheering.toDateString() + "}";
    }

    constructor(isSheared: boolean, lastSheering: Date, id: number, breed: string, bornOnDate: Date, isMeat: boolean) {
        super(id, breed, bornOnDate, isMeat);
        this.isSheared = isSheared;
        this.lastSheering = lastSheering;
    }

    /**
     * @return the isSheared
     */
    public isIsSheared(): boolean {
        return this.isSheared;
    }

    /**
     * @param isSheared the isSheared to set
     */
    public setIsSheared(isSheared: boolean): void {
        this.isSheared = isSheared;
    }

    /**
     * @return the lastSheering
     */
    public getLastSheering(): Date {
        return this.lastSheering;
    }

    /**
     * @param lastSheering the lastSheering to set
     */
    public setLastSheering(lastSheering: Date): void {
        this.lastSheering = lastSheering;
    }
}
