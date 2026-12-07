/**
 * Reglas de validación de un contacto. No depende del HTML, así que se puede
 * probar por separado y reutilizar en otros formularios.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class ContactValidator {
    public static readonly ID_MAX_LENGTH = 9;
    public static readonly NAME_MAX_LENGTH = 60;
    public static readonly PHONE_LENGTH = 10;
    public static readonly EMAIL_MAX_LENGTH = 80;
    public static readonly MIN_AGE = 18;
    public static readonly MAX_AGE = 100;

    /** Palabras de solo letras separadas por un único espacio. */
    private static readonly NAME_PATTERN = /^\p{L}+( \p{L}+)*$/u;
    /** Celular ecuatoriano: 10 dígitos que empiezan con 09. */
    private static readonly PHONE_PATTERN = /^09\d{8}$/;
    private static readonly ID_PATTERN = new RegExp(`^[1-9]\\d{0,${ContactValidator.ID_MAX_LENGTH - 1}}$`);
    private static readonly EMAIL_PATTERN =
        /^[A-Za-z0-9+_-]+(\.[A-Za-z0-9+_-]+)*@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)*\.[A-Za-z]{2,}$/;
    private static readonly DATE_SHAPE = /^(\d{2})\/(\d{2})\/(\d{4})$/;

    public static isValidId(id: string): boolean {
        return ContactValidator.ID_PATTERN.test(id);
    }

    public static isValidName(name: string): boolean {
        return ContactValidator.NAME_PATTERN.test(name);
    }

    public static isValidPhone(phone: string): boolean {
        return ContactValidator.PHONE_PATTERN.test(phone);
    }

    public static isValidEmail(email: string): boolean {
        return email.length <= ContactValidator.EMAIL_MAX_LENGTH && ContactValidator.EMAIL_PATTERN.test(email);
    }

    /**
     * Convierte el texto dd/MM/aaaa en Date y aplica todas las reglas de la
     * fecha de nacimiento. Lanza Error con el mensaje exacto para el usuario.
     */
    public static parseBirthDate(text: string): Date {
        const value = text.trim();
        if (!/\d/.test(value)) {
            throw new Error("La Fecha de nacimiento es obligatoria.");
        }
        const parts = ContactValidator.DATE_SHAPE.exec(value);
        if (!parts) {
            throw new Error("La Fecha de nacimiento está incompleta. Use el formato dd/MM/aaaa.");
        }
        const day = Number(parts[1]);
        const month = Number(parts[2]);
        const year = Number(parts[3]);
        const birthDate = new Date(year, month - 1, day);
        // new Date(2000, 1, 31) se "corre" al 2 de marzo; si cambió algo, la fecha no existe
        if (birthDate.getFullYear() !== year || birthDate.getMonth() !== month - 1 || birthDate.getDate() !== day) {
            throw new Error(`La fecha ${value} no existe en el calendario.`);
        }
        if (birthDate > new Date()) {
            throw new Error("La Fecha de nacimiento no puede ser una fecha futura.");
        }
        const age = ContactValidator.calculateAge(birthDate);
        if (age < ContactValidator.MIN_AGE || age > ContactValidator.MAX_AGE) {
            throw new Error(`La edad calculada es ${age} años; debe estar entre `
                + `${ContactValidator.MIN_AGE} y ${ContactValidator.MAX_AGE} años.`);
        }
        return birthDate;
    }

    public static calculateAge(birthDate: Date): number {
        const today = new Date();
        let age = today.getFullYear() - birthDate.getFullYear();
        const hadBirthday = today.getMonth() > birthDate.getMonth()
            || (today.getMonth() === birthDate.getMonth() && today.getDate() >= birthDate.getDate());
        if (!hadBirthday) {
            age--;
        }
        return age;
    }

    public static formatDate(date: Date): string {
        const day = String(date.getDate()).padStart(2, "0");
        const month = String(date.getMonth() + 1).padStart(2, "0");
        return `${day}/${month}/${date.getFullYear()}`;
    }
}
