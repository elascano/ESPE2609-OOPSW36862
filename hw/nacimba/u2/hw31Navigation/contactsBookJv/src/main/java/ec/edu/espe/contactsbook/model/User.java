package ec.edu.espe.contactsbook.model;

/**
 * Application user (login).
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class User {

    public static final String MANAGER = "Manager";
    public static final String FRIEND = "Friend";

    private final String userName;
    private final String passwordHash;
    private final String type;

    public User(String userName, String passwordHash, String type) {
        this.userName = userName;
        this.passwordHash = passwordHash;
        this.type = type;
    }

    public String getUserName() {
        return userName;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getType() {
        return type;
    }

    /** The Manager can add, edit and delete contacts; the Friend can only read. */
    public boolean isManager() {
        return MANAGER.equals(type);
    }
}
