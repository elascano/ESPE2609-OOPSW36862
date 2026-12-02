import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { SellAnimal } from "./SellAnimal";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Chicken extends FarmAnimal implements SellAnimal {
  constructor(
    private _isMolting: boolean,
    private _numberOfLaidEggsPerWeek: number,
    id: number,
    breed: string,
    bornOnDate: Date,
    isMeat: boolean = false
  ) {
    super(id, breed, bornOnDate, isMeat);
  }

  /**
   * Alimenta a la gallina con libras de maíz.
   * @param food normalmente maíz
   * @param amount cantidad en libras
   */
  feed(food: Food, amount: number): void {
    console.log(`feeding a chicken with ${amount} pound of ${food}`);
  }

  sellAnimal(price: number): void {
    console.log(`sold the chicken in ${price} dollars.`);
  }

  layAnEgg(): void {
    this._numberOfLaidEggsPerWeek++;
    console.log("chicken is laying an egg");
  }

  toString(): string {
    return (
      `Chicken{${super.toString()}isMolting=${this._isMolting}, ` +
      `numberOfLaidEggsPerWeek=${this._numberOfLaidEggsPerWeek}}`
    );
  }

  get isMolting(): boolean {
    return this._isMolting;
  }
  set isMolting(value: boolean) {
    this._isMolting = value;
  }

  get numberOfLaidEggsPerWeek(): number {
    return this._numberOfLaidEggsPerWeek;
  }
  set numberOfLaidEggsPerWeek(value: number) {
    this._numberOfLaidEggsPerWeek = value;
  }
}
