import { Location } from "./Location";

/**
 * Animales que pueden salir a pastar.
 * @author Denis Paucar, Sabor Code, @ESPE
 */
export interface GrazeAnimalI {
  sendToGraze(location: Location, date: Date): void;
}
