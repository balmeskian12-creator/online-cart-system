package service;

import model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service class for user account management.
 * Handles registration, login, and user lookup.
 * Demonstrates Java Collections and exception handling.
 */
public class UserService {

    private Map<String, User> usersByUsername;  // username -> User
    private Map<String, User> usersById;         // userId -> User
    private int userCounter;

    /** Constructs the UserService. */
    public UserService() {
        this.usersByUsername = new HashMap<>();
        this.usersById = new HashMap<>();
        this.userCounter = 100;
    }

    /**
     * Registers a new user account.
     * Validates username uniqueness and email format.
     *
     * @param username display name
     * @param email    email address
     * @param password login password
     * @param address  delivery address
     * @return the created User
     */
    public User register(String username, String email, String password, String address) {
        if (usersByUsername.containsKey(username.toLowerCase())) {
            throw new IllegalArgumentException("Username already taken: " + username);
        }

        String userId = "USR-" + (++userCounter);
        User newUser = new User(userId, username, email, password, address);
        usersByUsername.put(username.toLowerCase(), newUser);
        usersById.put(userId, newUser);
        System.out.println("[UserService] Registered: " + newUser);
        return newUser;
    }

    /**
     * Authenticates a user by username and password.
     * @param username entered username
     * @param password entered password
     * @return the authenticated User
     */
    public User login(String username, String password) {
        User user = usersByUsername.get(username.toLowerCase());
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + username);
        }
        if (!user.checkPassword(password)) {
            throw new SecurityException("Incorrect password for: " + username);
        }
        System.out.println("[UserService] Login successful: " + user.getUsername());
        return user;
    }

    /**
     * Retrieves a user by their ID.
     * @param userId the user ID
     * @return the user
     */
    public User getUserById(String userId) {
        User u = usersById.get(userId);
        if (u == null) throw new IllegalArgumentException("User not found: " + userId);
        return u;
    }

    /**
     * Returns all registered users.
     * @return list of users
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(usersById.values());
    }

    /** @return total registered users */
    public int getUserCount() { return usersById.size(); }
}
