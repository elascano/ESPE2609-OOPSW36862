import { FarmAnimal } from "./FarmAnimal";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Chicken extends FarmAnimal {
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

  layAnEgg(): void {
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
