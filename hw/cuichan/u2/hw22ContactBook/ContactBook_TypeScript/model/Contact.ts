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
  ) {
    this.gender = gender ? gender[0].toUpperCase() : "";
  }

  toString(): string {
    return (
      `id=${this.id}\nfullName=${this.fullName}\nemail=${this.email}\n` +
      `cellPhoneNumber=${this.cellPhoneNumber}\ninstagram=${this.instagram}\n` +
      `facebook=${this.facebook}\nisKnown=${this.isKnown}\ntype=${this.type}\n` +
      `gender=${this.gender}\nhobbies=${this.hobbies}\nbirthDate=${this.birthDate}\n` +
      `comments=${this.comments}`
    );
  }
}