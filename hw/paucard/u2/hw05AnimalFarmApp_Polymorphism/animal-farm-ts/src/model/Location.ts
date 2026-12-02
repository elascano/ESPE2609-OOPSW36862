/**
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export class Location {
  constructor(private _description: string) {}

  toString(): string {
    return `Location{description=${this._description}}`;
  }

  get description(): string {
    return this._description;
  }
  set description(value: string) {
    this._description = value;
  }
}
