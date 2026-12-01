package util;

import model.User;

public final class UserSession {
    private static User currentUser;

    private UserSession() {}

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void clear() {
        currentUser = null;
    }
}