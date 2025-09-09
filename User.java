package Project;

import java.util.UUID;

public class User {
    protected String userId;
    protected String name;
    protected String email;
    protected String role;
    private double wallet;

    public User(String name, String email, String role, double wallet) {
        this.userId = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.role = role;
        this.wallet = wallet;
    }

    // Getters and setters
    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public synchronized double getWallet() {
        return wallet;
    }

    public synchronized void addToWallet(double amount) {
        if (amount > 0) {
            wallet += amount;
        }
    }

    public synchronized boolean deductFromWallet(double amount) {
        if (amount > 0 && wallet >= amount) {
            wallet -= amount;
            return true;
        }
        return false;
    }

    // Polymorphic method to print user info
    public void displayUserInfo() {
        System.out.println(role + ": " + name + " (Email: " + email + ")");
    }
}
