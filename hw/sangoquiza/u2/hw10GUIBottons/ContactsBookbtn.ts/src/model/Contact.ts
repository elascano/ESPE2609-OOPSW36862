export class Contact {
  private id: number;
  private fullName: string;
  private email: string;
  private cellPhoneNumber: string;
  private instagram: string;
  private facebook: string;
  private isKnown: boolean;
  private type: string; // Friend / Family / Job Mate / Team Mate / High School / Gym
  private gender: string; // Male / Female
  private hobbies: string[];
  private birthDate: string;
  private comments: string;

  constructor(
    id: number,
    fullName: string,
    email: string,
    cellPhoneNumber: string,
    instagram: string,
    facebook: string,
    isKnown: boolean,
    type: string,
    gender: string,
    hobbies: string[],
    birthDate: string,
    comments: string
  ) {
    this.id = id;
    this.fullName = fullName;
    this.email = email;
    this.cellPhoneNumber = cellPhoneNumber;
    this.instagram = instagram;
    this.facebook = facebook;
    this.isKnown = isKnown;
    this.type = type;
    this.gender = gender;
    this.hobbies = hobbies;
    this.birthDate = birthDate;
    this.comments = comments;
  }

  public toString(): string {
    return (
      `Contact{\n` +
      ` id=${this.id}\n` +
      ` fullName=${this.fullName}\n` +
      ` email=${this.email}\n` +
      ` cellPhoneNumber=${this.cellPhoneNumber}\n` +
      ` instagram=${this.instagram}\n` +
      ` facebook=${this.facebook}\n` +
      ` isKnown=${this.isKnown}\n` +
      ` type=${this.type}\n` +
      ` gender=${this.gender}\n` +
      ` hobbies=${this.hobbies}\n` +
      ` birthDate=${this.birthDate}\n` +
      ` comments=${this.comments}}`
    );
  }

  // Getters y Setters
  public getId(): number { return this.id; }
  public setId(id: number): void { this.id = id; }

  public getFullName(): string { return this.fullName; }
  public setFullName(fullName: string): void { this.fullName = fullName; }

  public getEmail(): string { return this.email; }
  public setEmail(email: string): void { this.email = email; }

  public getCellPhoneNumber(): string { return this.cellPhoneNumber; }
  public setCellPhoneNumber(cellPhoneNumber: string): void { this.cellPhoneNumber = cellPhoneNumber; }

  public getInstagram(): string { return this.instagram; }
  public setInstagram(instagram: string): void { this.instagram = instagram; }

  public getFacebook(): string { return this.facebook; }
  public setFacebook(facebook: string): void { this.facebook = facebook; }

  public isIsKnown(): boolean { return this.isKnown; }
  public setIsKnown(isKnown: boolean): void { this.isKnown = isKnown; }

  public getType(): string { return this.type; }
  public setType(type: string): void { this.type = type; }

  public getGender(): string { return this.gender; }
  public setGender(gender: string): void { this.gender = gender; }

  public getHobbies(): string[] { return this.hobbies; }
  public setHobbies(hobbies: string[]): void { this.hobbies = hobbies; }

  public getBirthDate(): string { return this.birthDate; }
  public setBirthDate(birthDate: string): void { this.birthDate = birthDate; }

  public getComments(): string { return this.comments; }
  public setComments(comments: string): void { this.comments = comments; }
}
