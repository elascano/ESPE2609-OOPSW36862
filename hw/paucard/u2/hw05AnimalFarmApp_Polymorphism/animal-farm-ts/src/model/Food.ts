/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Food {
  constructor(private _description: string) {}

  toString(): string {
    return this._description;
  }

  get description(): string {
    return this._description;
  }
  set description(value: string) {
    this._description = value;
  }
}
