package ec.edu.espe.contactsbook.utils;

import ec.edu.espe.contactsbook.model.User;

/**
 * Keeps the user who is logged in.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public final class Session {

    private static User currentUser;

    private Session() {
    }

    public static User getUser() {
        return currentUser;
    }

    public static void setUser(User user) {
        currentUser = user;
    }

    public static boolean isManager() {
        return currentUser != null && currentUser.isManager();
    }
}
