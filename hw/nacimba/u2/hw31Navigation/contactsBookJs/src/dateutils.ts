/** Date helpers (format dd/MM/yyyy). */

/** Strict parse of dd/MM/yyyy; returns a local Date or null. */
function parseDate(text: string): Date | null {
    const m = /^(\d{2})\/(\d{2})\/(\d{4})$/.exec(text);
    if (!m) {
        return null;
    }
    const day = Number(m[1]), month = Number(m[2]), year = Number(m[3]);
    const date = new Date(year, month - 1, day);
    if (date.getFullYear() !== year || date.getMonth() !== month - 1 || date.getDate() !== day) {
        return null;
    }
    return date;
}

function pad2(n: number): string {
    return n < 10 ? "0" + n : String(n);
}

function formatDate(date: Date): string {
    return `${pad2(date.getDate())}/${pad2(date.getMonth() + 1)}/${date.getFullYear()}`;
}

function startOfToday(): Date {
    const now = new Date();
    return new Date(now.getFullYear(), now.getMonth(), now.getDate());
}

function ageOf(birth: Date, today: Date = startOfToday()): number {
    let age = today.getFullYear() - birth.getFullYear();
    if (today.getMonth() < birth.getMonth()
        || (today.getMonth() === birth.getMonth() && today.getDate() < birth.getDate())) {
        age--;
    }
    return age;
}

function birthdayInYear(birth: Date, year: number): Date {
    const date = new Date(year, birth.getMonth(), birth.getDate());
    if (date.getMonth() !== birth.getMonth()) { // 29 February in a non leap year
        return new Date(year, 1, 28);
    }
    return date;
}

/** Next birthday on or after `from`. */
function nextBirthday(birth: Date, from: Date): Date {
    const candidate = birthdayInYear(birth, from.getFullYear());
    return candidate.getTime() >= from.getTime() ? candidate : birthdayInYear(birth, from.getFullYear() + 1);
}

function daysBetween(a: Date, b: Date): number {
    return Math.round((b.getTime() - a.getTime()) / 86400000);
}

const MONTH_NAMES = ["January", "February", "March", "April", "May", "June", "July", "August",
    "September", "October", "November", "December"];
