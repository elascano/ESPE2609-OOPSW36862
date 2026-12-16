package ec.edu.espe.animalfarmapp.model;

/**
 *
 * @author Josselyn Ulcuango, CodeLex, @ESPE
 */
public class Food {

    private String description;

    @Override
    public String toString() {
        return description;
    }

    public Food(String description) {
        this.description = description;
    }

    /**
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }
}