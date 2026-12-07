import { ContactValidator } from "../utils/ContactValidator";

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class Contact {
    constructor(
        private _id: number,
        private _fullName: string,
        private _email: string,
        private _cellPhoneNumber: string,
        private _instagram: string,
        private _facebook: string,
        private _isKnow: boolean,
        private _type: string,
        private _gender: string,
        private _hobbies: string[],
        private _birthDay: Date,
        private _comments: string
    ) {
    }

    public toString(): string {
        return "id=" + this.id + ",\n fullName=" + this.fullName
            + ",\n email=" + this.email + ",\n cellPhoneNumber=" + this.cellPhoneNumber
            + ",\n instagram=" + this.instagram + ", facebook=" + this.facebook
            + ",\n isKnow=" + this.isKnow + ",\n type=" + this.type
            + ",\n gender=" + this.gender + ",\n hobbies=[" + this.hobbies.join(", ") + "]"
            + ",\n birthDay=" + ContactValidator.formatDate(this.birthDay)
            + ",\n age=" + this.age + ",\n comments=" + this.comments;
    }

    public get age(): number {
        return ContactValidator.calculateAge(this._birthDay);
    }

    public get id(): number { return this._id; }
    public set id(id: number) { this._id = id; }

    public get fullName(): string { return this._fullName; }
    public set fullName(fullName: string) { this._fullName = fullName; }

    public get email(): string { return this._email; }
    public set email(email: string) { this._email = email; }

    public get cellPhoneNumber(): string { return this._cellPhoneNumber; }
    public set cellPhoneNumber(cellPhoneNumber: string) { this._cellPhoneNumber = cellPhoneNumber; }

    public get instagram(): string { return this._instagram; }
    public set instagram(instagram: string) { this._instagram = instagram; }

    public get facebook(): string { return this._facebook; }
    public set facebook(facebook: string) { this._facebook = facebook; }

    public get isKnow(): boolean { return this._isKnow; }
    public set isKnow(isKnow: boolean) { this._isKnow = isKnow; }

    public get type(): string { return this._type; }
    public set type(type: string) { this._type = type; }

    public get gender(): string { return this._gender; }
    public set gender(gender: string) { this._gender = gender; }

    public get hobbies(): string[] { return this._hobbies; }
    public set hobbies(hobbies: string[]) { this._hobbies = hobbies; }

    public get birthDay(): Date { return this._birthDay; }
    public set birthDay(birthDay: Date) { this._birthDay = birthDay; }

    public get comments(): string { return this._comments; }
    public set comments(comments: string) { this._comments = comments; }
}
