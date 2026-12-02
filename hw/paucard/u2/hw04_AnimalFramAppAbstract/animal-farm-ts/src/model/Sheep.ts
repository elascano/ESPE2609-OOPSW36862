import { FarmAnimal, formatDate } from "./FarmAnimal";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Sheep extends FarmAnimal {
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
