package model;

/**
 * Represents a registered user in the system.
 * Demonstrates ENCAPSULATION and AGGREGATION (User HAS-A ShoppingCart).
 */
public class User {

    private String userId;
    private String username;
    private String email;
    private String passwordHash;
    private String address;
    private ShoppingCart cart; // Aggregation: User has a ShoppingCart

    /**
     * Constructs a new User and initializes their shopping cart.
     * @param userId   unique user ID
     * @param username display name
     * @param email    email address
     * @param password raw password (stored as hash)
     * @param address  delivery address
     */
    public User(String userId, String username, String email, String password, String address) {
        this.userId = userId;
        setUsername(username);
        setEmail(email);
        this.passwordHash = hashPassword(password);
        this.address = address;
        this.cart = new ShoppingCart(this); // Each user owns a cart
    }

    // ===================== Getters =====================

    /** @return user ID */
    public String getUserId() { return userId; }

    /** @return username */
    public String getUsername() { return username; }

    /** @return email address */
    public String getEmail() { return email; }

    /** @return delivery address */
    public String getAddress() { return address; }

    /** @return the user's shopping cart */
    public ShoppingCart getCart() { return cart; }

    // ===================== Setters with Validation =====================

    /**
     * Sets the username.
     * @param username must not be empty
     */
    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be blank.");
        }
        this.username = username.trim();
    }

    /**
     * Sets and validates the email.
     * @param email must contain '@'
     */
    public void setEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.email = email.trim();
    }

    /**
     * Sets the delivery address.
     * @param address delivery address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Verifies a plaintext password against the stored hash.
     * @param password the entered password
     * @return true if it matches
     */
    public boolean checkPassword(String password) {
        return this.passwordHash.equals(hashPassword(password));
    }

    /**
     * Simple password hashing simulation.
     * In production, use BCrypt or similar.
     * @param password raw password
     * @return hashed string
     */
    private String hashPassword(String password) {
        return "HASH_" + Integer.toHexString(password.hashCode());
    }

    @Override
    public String toString() {
        return String.format("User[%s | %s | %s]", userId, username, email);
    }
}
