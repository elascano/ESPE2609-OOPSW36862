import { Food } from "./Food";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */

/** Formatea una fecha como "día / mes / año" (igual que el toString original en Java). */
export function formatDate(date: Date): string {
  return `${date.getDate()} / ${date.getMonth() + 1} / ${date.getFullYear()}`;
}

export abstract class FarmAnimal {
  constructor(
    private _id: number,
    private _breed: string,
    private _bornOnDate: Date,
    private _isMeat: boolean
  ) {}

  /**
   * Alimenta al animal con una cantidad de comida.
   * @param food tipo de comida según el animal
   * @param amount cantidad
   */
  abstract feed(food: Food, amount: number): void;

  getAgeInMonths(): number {
    // TODO: pendiente de implementar (en el original Java devuelve 0)
    return 0;
  }

  toString(): string {
    return (
      `FarmAnimal{id=${this._id}, breed=${this._breed}, is meat=${this._isMeat}, ` +
      `bornOnDate=${formatDate(this._bornOnDate)}}, `
    );
  }

  get id(): number {
    return this._id;
  }
  set id(value: number) {
    this._id = value;
  }

  get breed(): string {
    return this._breed;
  }
  set breed(value: string) {
    this._breed = value;
  }

  get bornOnDate(): Date {
    return this._bornOnDate;
  }
  set bornOnDate(value: Date) {
    this._bornOnDate = value;
  }

  get isMeat(): boolean {
    return this._isMeat;
  }
  set isMeat(value: boolean) {
    this._isMeat = value;
  }
}
