/** Models and constants shared by the whole application. */

const MANAGER = "Manager";
const FRIEND = "Friend";

const CONTACT_TYPES: string[] = ["Family", "High School", "Job", "Team mate", "Gym", "Friend"];
const HOBBIES: string[] = ["Play the guitar", "Watch movies", "Play soccer", "Play Basketball",
    "Reading", "Cooking", "Running", "Swimming"];
const MAX_COMMENTS = 200;

interface User {
    userName: string;
    passwordHash: string;
    type: string; // Manager | Friend
}

interface Contact {
    id: number;
    fullName: string;
    email: string;
    cellPhoneNumber: string;
    instagram: string;
    facebook: string;
    isKnown: boolean;
    type: string;      // Family / High School / Job / Team mate / Gym / Friend
    gender: "M" | "F";
    hobbies: string[];
    birthDate: string; // dd/MM/yyyy
    comments: string;
}

type Cell = string | number;

interface ReportData {
    title: string;
    columns: string[];
    rows: Cell[][];
}

function genderName(contact: Contact): string {
    return contact.gender === "M" ? "Male" : "Female";
}

function contactToString(c: Contact): string {
    return `id=${c.id}\n fullName=${c.fullName}\n  email=${c.email}\n  cellPhoneNumber=${c.cellPhoneNumber}\n`
        + `  instagram=${c.instagram}\n  facebook=${c.facebook}\n  isKnown=${c.isKnown}\n  type=${c.type}\n`
        + `  gender=${c.gender}\n  hobbies=${c.hobbies.join(", ")}\n  birthDate=${c.birthDate}\n  comments=${c.comments}`;
}
