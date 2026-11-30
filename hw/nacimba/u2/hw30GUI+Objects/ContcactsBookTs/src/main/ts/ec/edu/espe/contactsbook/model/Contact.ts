/** Contact model. Author: Nacimba Mateo, Group5, @ESPE */
export function formatDate(date: Date): string {
  const dd = String(date.getDate()).padStart(2, "0");
  const mm = String(date.getMonth() + 1).padStart(2, "0");
  return `${dd}/${mm}/${date.getFullYear()}`;
}

export class Contact {
  constructor(
    public id: number,
    public fullName: string,
    public email: string,
    public cellPhoneNumber: string,
    public instagram: string,
    public facebook: string,
    public isKnown: boolean,
    public type: string,
    public gender: string, // one letter: "F" or "M"
    public hobbies: string[],
    public birthDate: Date,
    public comments: string,
  ) {}

  toString(): string {
    return (
      `id=${this.id}\n fullName=${this.fullName}` +
      `\n email=${this.email}\n cellPhoneNumber=${this.cellPhoneNumber}` +
      `\n instagram=${this.instagram}\n facebook=${this.facebook}` +
      `\nisKnown=${this.isKnown}\n type=${this.type}\n gender=${this.gender}` +
      `\n hobbies=[${this.hobbies.join(", ")}]\n birthDate=${formatDate(this.birthDate)}` +
      `\n comments=${this.comments}`
    );
  }
}
