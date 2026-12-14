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
        public birthDate: Date | null,
        public comments: string
    ) { }

    public toString(): string {
        const fecha = this.birthDate ? this.birthDate.toLocaleDateString('es-EC') : "null";
        return `Contact Details:\n` +
            ` - ID: ${this.id}\n - Full Name: ${this.fullName}\n - Email: ${this.email}\n ` +
            `- Cell Phone: ${this.cellPhoneNumber}\n - Instagram: ${this.instagram}\n ` +
            `- Facebook: ${this.facebook}\n - Known: ${this.isKnown ? "Yes" : "No"}\n ` +
            `- Type: ${this.type}\n - Gender: ${this.gender}\n - Hobbies: ${this.hobbies.join(", ")}\n ` +
            `- Birth Date: ${fecha}\n - Comments: ${this.comments}`;
    }
}