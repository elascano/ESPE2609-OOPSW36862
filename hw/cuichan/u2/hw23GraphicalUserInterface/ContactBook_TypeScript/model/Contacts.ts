class Contact {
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
    public comments: string = ""
  ) {}

  toString(): string {
    return (
      `\n id=${this.id}\n fullName=${this.fullName}` +
      `\n email=${this.email}\n cellPhoneNumber=${this.cellPhoneNumber}` +
      `\n instagram=${this.instagram},\n facebook=${this.facebook}` +
      `\n isKnown=${this.isKnown}\n type=${this.type}` +
      `\n gender=${this.gender}\n hobbies=${this.hobbies}` +
      `\n birthDate=${this.birthDate} comments=${this.comments}`
    );
  }
}