import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { GrazeAnimalI } from "./GrazeAnimalI";
import { Location } from "./Location";

/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class Cow extends FarmAnimal implements GrazeAnimalI {

    private isProducingMilk: boolean;
    private litersOfMilkPerWeek: number;

    // TypeScript no distingue int de float (todo es number), así que las
    // sobrecargas milk(), milk(float) y milk(int) de Java quedan en una sola
    // implementación con firmas de sobrecarga.
    public milk(): void;
    public milk(liters: number): void;
    public milk(liters?: number): void {
        if (liters === undefined) {
            console.log("this cow has produced --->" + this.litersOfMilkPerWeek + "liters per week");
            return;
        }
        this.litersOfMilkPerWeek += liters;
        console.log("milking the cow... we got --->" + liters + " liters today");
        console.log("this cow has produced --->" + this.litersOfMilkPerWeek + "liters per week");
    }

    public override feed(food: Food, amount: number): void {
        console.log("feeding the cow with " + amount + " of " + food);
    }

    constructor(isProducingMilk: boolean, litersOfMilkPerWeek: number, id: number, breed: string, bornOnDate: Date, isMeat: boolean) {
        super(id, breed, bornOnDate, isMeat);
        this.isProducingMilk = isProducingMilk;
        this.litersOfMilkPerWeek = litersOfMilkPerWeek;
    }

    public sendToGraze(location: Location, date: Date): void {
        console.log("send the cow to " + location + " at " + date.getHours() + " : " + date.getMinutes());
    }

    public override toString(): string {
        return "Cow{" + super.toString() + "isProducingMilk=" + this.isProducingMilk + ", litersOfMilkPerWeek=" + this.litersOfMilkPerWeek + "}";
    }

    /**
     * @return the isProducingMilk
     */
    public isIsProducingMilk(): boolean {
        return this.isProducingMilk;
    }

    /**
     * @param isProducingMilk the isProducingMilk to set
     */
    public setIsProducingMilk(isProducingMilk: boolean): void {
        this.isProducingMilk = isProducingMilk;
    }

    /**
     * @return the litersOfMilkPerWeek
     */
    public getLitersOfMilkPerWeek(): number {
        return this.litersOfMilkPerWeek;
    }

    /**
     * @param litersOfMilkPerWeek the litersOfMilkPerWeek to set
     */
    public setLitersOfMilkPerWeek(litersOfMilkPerWeek: number): void {
        this.litersOfMilkPerWeek = litersOfMilkPerWeek;
    }
}
