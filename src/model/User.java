package model;

// Abstraction: Abstract class
public abstract class User {

    // Encapsulation: private fields
    private int userId;
    private String name;
    private String email;
    private String password;
    private String phone;

    // Static field: tracks total users
    private static int totalUsers = 0;

    // Final field: maximum login attempts
    public static final int MAX_LOGIN_ATTEMPTS = 3;

    // Constructor - uses 'this'
    public User(int userId, String name, String email, String password, String phone) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        totalUsers++;
    }

    // Abstraction: abstract method - must be overridden
    public abstract void showDashboard();

    // Abstraction: abstract method
    public abstract String getRole();

    // Encapsulation: Getters & Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    // Static method
    public static int getTotalUsers() { return totalUsers; }
    public static void resetTotalUsers() { totalUsers = 0; }

    @Override
    public String toString() {
        return "User[ID=" + userId + ", Name=" + name + ", Email=" + email + ", Role=" + getRole() + "]";
    }
}
