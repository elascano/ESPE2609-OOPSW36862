import { FarmAnimal } from "./FarmAnimal";
import { Food } from "./Food";
import { SellAnimal } from "./SellAnimal";

/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Pig extends FarmAnimal implements SellAnimal {
  constructor(
    private _isWallowing: boolean,
    private _weightGainPerWeek: number,
    id: number,
    breed: string,
    bornOnDate: Date,
    isMeat: boolean
  ) {
    super(id, breed, bornOnDate, isMeat);
  }

  showPigMeatCuts(): void {
    const meatCuts = [
      "head", "cheek", "picnic", "clear plate", "boston shoulder", "back fat",
      "loin", "ribs", "bacon", "leg", "ham", "hock",
    ];
    console.log(`Available cuts for the pig: [${meatCuts.join(", ")}]`);
  }

  /** Era `getWeightGainPerWeek(int)` en Java: en realidad solo imprime un mensaje. */
  showWeightGain(weightGain: number): void {
    console.log(`the pig has gained ${weightGain} kg of weight`);
  }

  feed(food: Food, amount: number): void {
    console.log(`feeding the pig with ${amount} kg of ${food}`);
  }

  sellAnimal(price: number): void {
    console.log(`sold the pig in ${price} dollars.`);
  }

  toString(): string {
    return (
      `Pig{${super.toString()}isWallowing=${this._isWallowing}, ` +
      `weightGainPerWeek=${this._weightGainPerWeek}}`
    );
  }

  get isWallowing(): boolean {
    return this._isWallowing;
  }
  set isWallowing(value: boolean) {
    this._isWallowing = value;
  }

  get weightGainPerWeek(): number {
    return this._weightGainPerWeek;
  }
  set weightGainPerWeek(value: number) {
    this._weightGainPerWeek = value;
  }
}
