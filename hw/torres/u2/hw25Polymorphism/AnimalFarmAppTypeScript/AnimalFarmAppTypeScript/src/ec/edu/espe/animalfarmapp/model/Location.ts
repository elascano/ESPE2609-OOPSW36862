/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export class Location {

    private description: string;

    public toString(): string {
        return "Location{" + "description=" + this.description + "}";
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
