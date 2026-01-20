package storage;

import model.User;

import java.util.HashMap;
import java.util.Map;


public class UserStore {
    private static final Map<String, User> USERS = new HashMap<>();


    static {
        USERS.put("admin", new User("admin", "admin", "ADMIN"));
    }


    public static void add(User user) {
        USERS.put(user.getUsername(), user);
    }


    public static User get(String username) {
        return USERS.get(username);
    }
}