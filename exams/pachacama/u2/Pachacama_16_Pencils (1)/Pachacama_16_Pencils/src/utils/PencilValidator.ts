// @author Andrés Pachacama, ByteWorks, @ESPE
export class PencilValidator {
    public static isValidId(value: string): boolean {
        return /^[1-9]\d{0,5}$/.test(value.trim());
    }

    public static isValidDescription(value: string): boolean {
        const text = value.trim();
        return text.length >= 3 && text.length <= 40;
    }

    public static isValidQuantity(value: string): boolean {
        return /^\d{1,6}$/.test(value.trim());
    }

    public static isValidUnitPrice(value: string): boolean {
        return /^\d{1,4}(\.\d{1,2})?$/.test(value.trim()) && Number(value) > 0;
    }
}
