import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { GrazeAnimalI } from "./GrazeAnimalI";
import { Location } from "./Location";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Cow extends FarmAnimal implements GrazeAnimalI {
  constructor(
    private _isProducingMilk: boolean,
    private _litersOfMilkPerWeek: number,
    id: number,
    breed: string,
    bornOnDate: Date,
    isMeat: boolean
  ) {
    super(id, breed, bornOnDate, isMeat);
  }

  /**
   * Sin argumentos: muestra la producción semanal.
   * Con `liters`: ordeña la vaca, suma los litros y muestra la producción semanal.
   * (Reemplaza las 3 sobrecargas de Java: milk(), milk(float) y milk(int)).
   */
  milk(liters?: number): void {
    if (liters !== undefined) {
      this._litersOfMilkPerWeek += liters;
      console.log(`milking the cow... we got ---> ${liters} liters today`);
    }
    console.log(`this cow has produced ---> ${this._litersOfMilkPerWeek} liters per week`);
  }

  feed(food: Food, amount: number): void {
    console.log(`feeding the cow with ${amount} of ${food}`);
  }

  sendToGraze(location: Location, date: Date): void {
    console.log(`send the cow to ${location} at ${date.getHours()} : ${date.getMinutes()}`);
  }

  toString(): string {
    return (
      `Cow{${super.toString()}isProducingMilk=${this._isProducingMilk}, ` +
      `litersOfMilkPerWeek=${this._litersOfMilkPerWeek}}`
    );
  }

  get isProducingMilk(): boolean {
    return this._isProducingMilk;
  }
  set isProducingMilk(value: boolean) {
    this._isProducingMilk = value;
  }

  get litersOfMilkPerWeek(): number {
    return this._litersOfMilkPerWeek;
  }
  set litersOfMilkPerWeek(value: number) {
    this._litersOfMilkPerWeek = value;
  }
}
