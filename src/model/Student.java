package model;

import java.util.ArrayList;
import java.util.List;

// Inheritance: Student extends User
// Interface implementation: Loginable, Notifiable
public class Student extends User implements Loginable, Notifiable {

    // Encapsulation: private fields
    private String studentId;
    private String department;
    private int year;
    private List<String> notifications;
    private boolean loggedIn;
    private List<Integer> registeredEventIds;
    private List<Integer> joinedClubIds;

    // Static field: total students
    private static int totalStudents = 0;

    // Constructor using 'super'
    public Student(int userId, String name, String email, String password, String phone,
                   String studentId, String department, int year) {
        super(userId, name, email, password, phone); // super constructor
        this.studentId = studentId;
        this.department = department;
        this.year = year;
        this.notifications = new ArrayList<>();
        this.loggedIn = false;
        this.registeredEventIds = new ArrayList<>();
        this.joinedClubIds = new ArrayList<>();
        totalStudents++;
    }

    // Polymorphism: Override abstract method from User
    @Override
    public void showDashboard() {
        System.out.println("\n========== STUDENT DASHBOARD ==========");
        System.out.println("Welcome, " + getName() + "! (" + studentId + ")");
        System.out.println("Department : " + department);
        System.out.println("Year       : " + year);
        System.out.println("Events Registered : " + registeredEventIds.size());
        System.out.println("Clubs Joined      : " + joinedClubIds.size());
        System.out.println("Notifications     : " + notifications.size());
        System.out.println("========================================\n");
    }

    // Polymorphism: Override getRole()
    @Override
    public String getRole() {
        return "STUDENT";
    }

    // Loginable interface implementation
    @Override
    public boolean login(String email, String password) {
        if (getEmail().equals(email) && getPassword().equals(password)) {
            this.loggedIn = true;
            sendNotification("You have successfully logged in.");
            return true;
        }
        return false;
    }

    @Override
    public void logout() {
        this.loggedIn = false;
        System.out.println(getName() + " logged out successfully.");
    }

    @Override
    public boolean isLoggedIn() {
        return loggedIn;
    }

    // Notifiable interface implementation
    @Override
    public void sendNotification(String message) {
        notifications.add("[NOTIFICATION] " + message);
    }

    @Override
    public List<String> getNotifications() {
        return new ArrayList<>(notifications);
    }

    @Override
    public void clearNotifications() {
        notifications.clear();
    }

    // Getters & Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public List<Integer> getRegisteredEventIds() { return registeredEventIds; }
    public void addRegisteredEvent(int eventId) { this.registeredEventIds.add(eventId); }

    public List<Integer> getJoinedClubIds() { return joinedClubIds; }
    public void addJoinedClub(int clubId) { this.joinedClubIds.add(clubId); }

    public static int getTotalStudents() { return totalStudents; }
    public static void resetTotalStudents() { totalStudents = 0; }

    @Override
    public String toString() {
        return "Student[ID=" + studentId + ", Name=" + getName() + ", Dept=" + department + ", Year=" + year + "]";
    }
}
