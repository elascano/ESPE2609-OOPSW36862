/** Controllers: users and contacts are stored as text in a key/value storage (localStorage). */

interface KeyValueStorage {
    getItem(key: string): string | null;
    setItem(key: string, value: string): void;
}

const USERS_KEY = "contactsbook.users";
const CONTACTS_KEY = "contactsbook.contacts";

class UserController {
    private users: User[] = [];

    constructor(private storage: KeyValueStorage) {
        const raw = storage.getItem(USERS_KEY);
        if (raw === null) {
            this.users = [
                { userName: "Mateo", passwordHash: sha256Hex("Nacimba"), type: MANAGER },
                { userName: "Matias", passwordHash: sha256Hex("Paucar"), type: FRIEND },
            ];
            storage.setItem(USERS_KEY, JSON.stringify(this.users));
        } else {
            this.users = JSON.parse(raw) as User[];
        }
    }

    /** Returns the user when the three values match, otherwise null. */
    authenticate(userName: string, password: string, type: string): User | null {
        const hash = sha256Hex(password);
        return this.users.find((u) => u.userName === userName && u.passwordHash === hash && u.type === type) ?? null;
    }
}

class ContactController {
    private contacts: Contact[] = [];

    constructor(private storage: KeyValueStorage) {
        const raw = storage.getItem(CONTACTS_KEY);
        if (raw === null) {
            this.contacts = ContactController.seed();
            this.save();
        } else {
            this.contacts = JSON.parse(raw) as Contact[];
        }
    }

    private save(): void {
        this.storage.setItem(CONTACTS_KEY, JSON.stringify(this.contacts));
    }

    findAll(): Contact[] {
        return [...this.contacts].sort((a, b) => a.id - b.id);
    }

    findById(id: number): Contact | undefined {
        return this.contacts.find((c) => c.id === id);
    }

    existsId(id: number): boolean {
        return this.findById(id) !== undefined;
    }

    existsEmail(email: string, ignoreId = -1): boolean {
        return this.contacts.some((c) => c.id !== ignoreId && c.email.toLowerCase() === email.toLowerCase());
    }

    existsCellPhone(phone: string, ignoreId = -1): boolean {
        return this.contacts.some((c) => c.id !== ignoreId && c.cellPhoneNumber === phone);
    }

    add(contact: Contact): void {
        this.contacts.push(contact);
        this.save();
    }

    update(contact: Contact): void {
        const index = this.contacts.findIndex((c) => c.id === contact.id);
        if (index >= 0) {
            this.contacts[index] = contact;
            this.save();
        }
    }

    delete(id: number): boolean {
        const before = this.contacts.length;
        this.contacts = this.contacts.filter((c) => c.id !== id);
        const removed = before !== this.contacts.length;
        if (removed) {
            this.save();
        }
        return removed;
    }

    /** field: All fields / ID / Full Name / Email / Cell Phone; gender: "M", "F" or "" for all. */
    search(field: string, text: string, type: string, gender: string): Contact[] {
        const needle = text.trim().toLowerCase();
        return this.findAll().filter((c) => {
            if (type && type !== c.type) {
                return false;
            }
            if (gender && gender !== c.gender) {
                return false;
            }
            if (needle === "") {
                return true;
            }
            const id = String(c.id), name = c.fullName.toLowerCase(), email = c.email.toLowerCase();
            switch (field) {
                case "ID": return id === needle;
                case "Full Name": return name.includes(needle);
                case "Email": return email.includes(needle);
                case "Cell Phone": return c.cellPhoneNumber.includes(needle);
                default: return id === needle || name.includes(needle) || email.includes(needle)
                    || c.cellPhoneNumber.includes(needle);
            }
        });
    }

    upcomingBirthdays(limit: number): Contact[] {
        const today = startOfToday();
        const key = (c: Contact): number => nextBirthday(parseDate(c.birthDate) as Date, today).getTime();
        return this.findAll().sort((a, b) => key(a) - key(b)).slice(0, limit);
    }

    private static seed(): Contact[] {
        return [
            { id: 1, fullName: "Mateo Nacimba", email: "mateo.nacimba@espe.edu.ec", cellPhoneNumber: "0991234567",
                instagram: "mateo.nacimba", facebook: "mateo.nacimba", isKnown: true, type: "Friend", gender: "M",
                hobbies: ["Play soccer", "Reading"], birthDate: "03/12/2006", comments: "Project partner" },
            { id: 2, fullName: "Matias Paucar", email: "matias.paucar@espe.edu.ec", cellPhoneNumber: "0987654321",
                instagram: "matias.paucar", facebook: "", isKnown: true, type: "Team mate", gender: "M",
                hobbies: ["Play the guitar", "Watch movies"], birthDate: "25/03/2007", comments: "" },
            { id: 3, fullName: "Daniela Torres", email: "daniela.torres@gmail.com", cellPhoneNumber: "0991112233",
                instagram: "dani_torres", facebook: "daniela.torres", isKnown: true, type: "High School", gender: "F",
                hobbies: ["Cooking", "Swimming"], birthDate: "30/11/2006", comments: "Math classmate" },
            { id: 4, fullName: "Carlos Andrade", email: "carlos.andrade@hotmail.com", cellPhoneNumber: "0974445566",
                instagram: "", facebook: "", isKnown: false, type: "Gym", gender: "M",
                hobbies: ["Running", "Play Basketball"], birthDate: "14/07/1999", comments: "Met at the gym" },
            { id: 5, fullName: "Lucia Mendoza", email: "lucia.mendoza@outlook.com", cellPhoneNumber: "0963332211",
                instagram: "lucia.m", facebook: "lucia.mendoza", isKnown: true, type: "Family", gender: "F",
                hobbies: ["Cooking", "Reading", "Watch movies"], birthDate: "20/01/1985", comments: "Aunt" },
            { id: 6, fullName: "Jorge Salazar", email: "jorge.salazar@empresa.com", cellPhoneNumber: "0958887766",
                instagram: "jorge_sal", facebook: "", isKnown: false, type: "Job", gender: "M",
                hobbies: ["Play soccer"], birthDate: "09/09/1992", comments: "Coworker" },
        ];
    }
}
