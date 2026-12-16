export class Contacts {
    public id: number;
    public fullName: string;
    public email: string;
    public cellPhoneNumber: string;
    public instagram: string;
    public facebook: string;
    public isKnown: boolean;
    public type: string;
    public gender: string;
    public hobbies: string[];
    public birthDate: string;
    public comments: string;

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
            `ID: ${this.id}\n` +
            `Full Name: ${this.fullName}\n` +
            `E-mail: ${this.email}\n` +
            `Cell Phone: ${this.cellPhoneNumber}\n` +
            `Instagram: ${this.instagram}\n` +
            `Facebook: ${this.facebook}\n` +
            `Known: ${this.isKnown ? "Yes" : "No"}\n` +
            `Type: ${this.type}\n` +
            `Gender: ${this.gender}\n` +
            `Hobbies: ${this.hobbies.length > 0 ? this.hobbies.join(", ") : "None"}\n` +
            `Birth Date: ${this.birthDate}\n` +
            `Comments: ${this.comments}`
        );
    }
}