import dao.StudentDAO;
import exception.InvalidLoginException;
import exception.UniversitySystemException;
import model.Admin;
import model.Student;
import service.ClubService;
import service.EventService;
import service.StudentService;
import ui.AdminPanel;
import ui.StudentPanel;
import util.DatabaseConnection;
import util.FileHandler;

import java.util.Scanner;

public class Main {

    private static StudentService studentService = new StudentService();
    private static EventService eventService = new EventService();
    private static ClubService clubService = new ClubService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║  UNIVERSITY EVENT & CLUB MANAGEMENT      ║");
        System.out.println("║  Smart System v3.0                       ║");
        System.out.println("╚══════════════════════════════════════════╝");


        System.out.println("\n[SYSTEM] Testing database connection...");
        boolean dbConnected = DatabaseConnection.testConnection();
        if (dbConnected) {
            System.out.println("[SYSTEM] Database connected successfully!");
        } else {
            System.out.println("[SYSTEM] WARNING: Database not connected. Running in offline mode.");
            System.out.println("[SYSTEM] Check util/DatabaseConnection.java for DB credentials.");
        }


        seedDefaultAdmin();


        boolean systemRunning = true;
        while (systemRunning) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Student Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Student Register");
            System.out.println("4. View All Events (Public)");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    studentLogin();
                    break;
                case 2:
                    adminLogin();
                    break;
                case 3:
                    registerStudent();
                    break;
                case 4:
                    eventService.getAllEvents();
                    eventService.displayAllEvents();
                    break;
                case 0:
                    System.out.println("\nThank you for using University Event System. Goodbye!");
                    DatabaseConnection.closeConnection();
                    systemRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }



    private static void studentLogin() {
        System.out.println("\n-- STUDENT LOGIN --");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        try {
            Student student = studentService.login(email, password);
            StudentPanel panel = new StudentPanel(student, studentService, eventService, clubService, scanner);
            panel.show();
        } catch (InvalidLoginException e) {
            System.out.println("Login failed: " + e.getMessage());
        }
    }

    private static void adminLogin() {
        System.out.println("\n-- ADMIN LOGIN --");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();


        if ("admin@university.edu".equals(email) && "admin123".equals(password)) {
            Admin admin = new Admin(1, "System Administrator", email, password,
                                   "9876543210", "ADM001", "Event Coordinator");
            AdminPanel panel = new AdminPanel(admin, studentService, eventService, clubService, scanner);
            panel.show();
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    private static void registerStudent() {
        System.out.println("\n-- STUDENT REGISTRATION --");
        try {
            System.out.print("Full Name: ");        String name = scanner.nextLine();
            System.out.print("Email: ");            String email = scanner.nextLine();
            System.out.print("Password: ");         String pass = scanner.nextLine();
            System.out.print("Phone (10 digits): ");String phone = scanner.nextLine();
            System.out.print("Student ID (e.g. CS2024001): "); String sid = scanner.nextLine();
            System.out.print("Department: ");       String dept = scanner.nextLine();
            System.out.print("Year (1-5): ");       int year = Integer.parseInt(scanner.nextLine());

            studentService.registerStudent(name, email, pass, phone, sid, dept, year);
            System.out.println("Registration complete! You can now login.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid year input.");
        } catch (UniversitySystemException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }


    private static void seedDefaultAdmin() {
        FileHandler.logEvent("=== System Started ===");
        System.out.println("\n[INFO] Default Admin Credentials:");
        System.out.println("       Email   : admin@university.edu");
        System.out.println("       Password: admin123\n");
    }
}
