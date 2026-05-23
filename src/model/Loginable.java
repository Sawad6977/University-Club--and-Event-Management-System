package model;

// Interface concept
public interface Loginable {
    boolean login(String email, String password);
    void logout();
    boolean isLoggedIn();
}
