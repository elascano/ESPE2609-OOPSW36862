/**
 * Filtro de entrada para <input>: bloquea, mientras el usuario escribe o pega
 * texto, los caracteres no permitidos y el texto que supera la longitud máxima.
 * Equivale al DocumentFilter de la versión Java.
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
export class InputFilter {
    private constructor(private readonly allowedCharacter: RegExp, private readonly maxLength: number) {
    }

    /** Letras de cualquier alfabeto (incluye tildes, ñ y ü) y espacios. */
    public static lettersAndSpaces(maxLength: number): InputFilter {
        return new InputFilter(/^[\p{L} ]$/u, maxLength);
    }

    /** Solo dígitos 0-9. */
    public static digitsOnly(maxLength: number): InputFilter {
        return new InputFilter(/^[0-9]$/, maxLength);
    }

    public accepts(text: string): boolean {
        return [...text].length <= this.maxLength
            && [...text].every((character) => this.allowedCharacter.test(character));
    }

    public applyTo(input: HTMLInputElement): void {
        let lastValidValue = input.value;
        input.addEventListener("input", () => {
            if (this.accepts(input.value)) {
                lastValidValue = input.value;
            } else {
                const cursor = Math.max(0, (input.selectionStart ?? 1) - (input.value.length - lastValidValue.length));
                input.value = lastValidValue;
                input.setSelectionRange(cursor, cursor);
                input.classList.add("rejected");
                setTimeout(() => input.classList.remove("rejected"), 250);
            }
        });
    }
}
