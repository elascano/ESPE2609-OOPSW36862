/**
 * Interface for animals that can be fed by the farmer.
 * @author Renata Olalla, Binary Bosses, @ESPE
 */
export interface Feed {
    feed(food: string, kilograms: number): void;
}
