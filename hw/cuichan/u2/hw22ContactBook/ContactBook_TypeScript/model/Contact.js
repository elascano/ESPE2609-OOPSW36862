"use strict";
class Contact {
    id;
    fullName;
    email;
    cellPhoneNumber;
    instagram;
    facebook;
    isKnown;
    type;
    gender;
    hobbies;
    birthDate;
    comments;
    constructor(id, fullName, email, cellPhoneNumber, instagram, facebook, isKnown, type, gender, hobbies, birthDate, comments = "") {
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
        this.gender = gender ? gender[0].toUpperCase() : "";
    }
    toString() {
        return (`id=${this.id}\nfullName=${this.fullName}\nemail=${this.email}\n` +
            `cellPhoneNumber=${this.cellPhoneNumber}\ninstagram=${this.instagram}\n` +
            `facebook=${this.facebook}\nisKnown=${this.isKnown}\ntype=${this.type}\n` +
            `gender=${this.gender}\nhobbies=${this.hobbies}\nbirthDate=${this.birthDate}\n` +
            `comments=${this.comments}`);
    }
}
