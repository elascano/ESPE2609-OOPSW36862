/**
 * @author Paucar Matias, ByteWorks, @ESPE
 */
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
    public gender: string,
    public hobbies: string[],
    public birthDate: Date,
    public comments: string
  ) {}

  toString(): string {
    return [
      `id=${this.id}`,
      `fullName=${this.fullName}`,
      `email=${this.email}`,
      `cellPhoneNumber=${this.cellPhoneNumber}`,
      `instagram=${this.instagram}`,
      `facebook=${this.facebook}`,
      `isKnown=${this.isKnown}`,
      `type=${this.type}`,
      `gender=${this.gender}`,
      `hobbies=${this.hobbies.join(", ")}`,
      `birthDate=${this.birthDate.toLocaleDateString("es-EC")}`,
      `comments=${this.comments}`
    ].join("\n");
  }
}
