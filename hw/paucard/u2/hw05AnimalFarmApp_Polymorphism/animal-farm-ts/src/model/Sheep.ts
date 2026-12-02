import { FarmAnimal, formatDate } from "./FarmAnimal";
import { Food } from "./Food";
import { GrazeAnimalI } from "./GrazeAnimalI";
import { Location } from "./Location";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Sheep extends FarmAnimal implements GrazeAnimalI {
  constructor(
    private _isSheared: boolean,
    private _lastShearing: Date,
    id: number,
    breed: string,
    bornOnDate: Date,
    isMeat: boolean
  ) {
    super(id, breed, bornOnDate, isMeat);
  }

  shearSheep(): void {
    console.log("Sheep is sheared");
  }

  feed(food: Food, amount: number): void {
    console.log(`feeding the sheep with ${amount} kg of ${food}`);
  }

  sendToGraze(location: Location, date: Date): void {
    console.log(`send the sheep to ${location} at ${date.getHours()} : ${date.getMinutes()}`);
  }

  toString(): string {
    return (
      `Sheep{${super.toString()}isSheared=${this._isSheared}, ` +
      `lastShearing=${formatDate(this._lastShearing)}}`
    );
  }

  get isSheared(): boolean {
    return this._isSheared;
  }
  set isSheared(value: boolean) {
    this._isSheared = value;
  }

  get lastShearing(): Date {
    return this._lastShearing;
  }
  set lastShearing(value: Date) {
    this._lastShearing = value;
  }
}
