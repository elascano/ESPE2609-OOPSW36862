/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class Food {

    private description: string;

    public toString(): string {
        return this.description;
    }

    constructor(description: string) {
        this.description = description;
    }

    /**
     * @return the description
     */
    public getDescription(): string {
        return this.description;
    }

    /**
     * @param description the description to set
     */
    public setDescription(description: string): void {
        this.description = description;
    }
}
