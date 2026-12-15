import { FarmAnimal } from "./FarmAnimal";
import { Graze } from "./Graze";
import { Feed } from "./Feed";

/**
 * @author Renata Olalla, Binary Bosses, @ESPE
 */
export class Sheep extends FarmAnimal implements Graze, Feed {
    private _isSheared: boolean;
    private _lastSheering: Date;

    constructor(isSheared: boolean, lastSheering: Date,
                id: number, breed: string, bornOnDate: Date, isMeat: boolean) {
        super(id, breed, bornOnDate, isMeat);
        this._isSheared = isSheared;
        this._lastSheering = lastSheering;
    }

    public shearSheep(): void {
        this._isSheared = true;
        this._lastSheering = new Date();
        console.log("Sheep is sheared");
    }

    // ---------- interface Graze ----------
    public graze(location: string): void {
        console.log("sheep " + this.id + " is grazing in " + location);
    }

    // ---------- interface Feed ----------
    public feed(food: string, kilograms: number): void {
        console.log("sheep " + this.id + " is eating " + kilograms + " kg of " + food);
    }

    // ---------- new methods ----------
    public isReadyToShear(): boolean {
        return !this._isSheared;
    }

    public growWool(): void {
        this._isSheared = false;
        console.log("sheep " + this.id + " has grown its wool again");
    }

    public override toString(): string {
        return "Sheep{" + super.toString() + "isSheared=" + this._isSheared +
            ", lastSheering=" + FarmAnimal.formatDate(this._lastSheering) + "}";
    }

    public get isSheared(): boolean { return this._isSheared; }
    public set isSheared(value: boolean) { this._isSheared = value; }

    public get lastSheering(): Date { return this._lastSheering; }
    public set lastSheering(value: Date) { this._lastSheering = value; }
}
