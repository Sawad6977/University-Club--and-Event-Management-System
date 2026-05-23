package model;

import java.util.ArrayList;
import java.util.List;

public class Admin extends User implements Loginable, Notifiable {

    private String adminCode;
    private String designation;
    private boolean loggedIn;
    private List<String> notifications;


    private static int totalAdmins = 0;


    public Admin(int userId, String name, String email, String password, String phone,
                 String adminCode, String designation) {
        super(userId, name, email, password, phone); // super keyword
        this.adminCode = adminCode;
        this.designation = designation;
        this.loggedIn = false;
        this.notifications = new ArrayList<>();
        totalAdmins++;
    }


    @Override
    public void showDashboard() {
        System.out.println("\n========== ADMIN DASHBOARD ==========");
        System.out.println("Welcome Admin, " + getName() + "!");
        System.out.println("Admin Code  : " + adminCode);
        System.out.println("Designation : " + designation);
        System.out.println("Total Users : " + User.getTotalUsers());
        System.out.println("======================================\n");
    }


    @Override
    public String getRole() {
        return "ADMIN";
    }


    @Override
    public boolean login(String email, String password) {
        if (getEmail().equals(email) && getPassword().equals(password)) {
            this.loggedIn = true;
            return true;
        }
        return false;
    }

    @Override
    public void logout() {
        this.loggedIn = false;
        System.out.println("Admin " + getName() + " logged out.");
    }

    @Override
    public boolean isLoggedIn() { return loggedIn; }

    // Notifiable interface
    @Override
    public void sendNotification(String message) {
        notifications.add("[ADMIN NOTIFICATION] " + message);
    }

    @Override
    public List<String> getNotifications() { return new ArrayList<>(notifications); }

    @Override
    public void clearNotifications() { notifications.clear(); }

    public String getAdminCode() { return adminCode; }
    public void setAdminCode(String adminCode) { this.adminCode = adminCode; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public static int getTotalAdmins() { return totalAdmins; }
    public static void resetTotalAdmins() { totalAdmins = 0; }

    @Override
    public String toString() {
        return "Admin[Code=" + adminCode + ", Name=" + getName() + ", Designation=" + designation + "]";
    }
}
