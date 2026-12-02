import { FarmAnimal } from "./FarmAnimal";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Cow extends FarmAnimal {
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

  milk(): void {
    console.log("cow is producing milk");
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
