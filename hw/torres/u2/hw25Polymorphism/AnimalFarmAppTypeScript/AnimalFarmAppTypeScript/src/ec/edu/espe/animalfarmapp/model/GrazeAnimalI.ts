import { Location } from "./Location";

/**
 *
 * @author Ostin Torres, CodeLex,@ESPE
 */
export interface GrazeAnimalI {

    sendToGraze(location: Location, date: Date): void;
}
