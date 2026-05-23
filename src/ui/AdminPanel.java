package ui;

import exception.*;
import model.*;
import service.*;

import java.util.List;
import java.util.Scanner;

/**
 * Admin Panel - Console UI for admin operations
 */
public class AdminPanel {

    private Admin currentAdmin;
    private StudentService studentService;
    private EventService eventService;
    private ClubService clubService;
    private Scanner scanner;

    public AdminPanel(Admin admin, StudentService ss, EventService es, ClubService cs, Scanner scanner) {
        this.currentAdmin = admin;
        this.studentService = ss;
        this.eventService = es;
        this.clubService = cs;
        this.scanner = scanner;
    }

    public void show() {
        currentAdmin.showDashboard(); // Polymorphism

        boolean running = true;
        while (running) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1.  Add Technical Event");
            System.out.println("2.  Add Cultural Event");
            System.out.println("3.  Add Sports Event");
            System.out.println("4.  Approve Event");
            System.out.println("5.  Cancel Event");
            System.out.println("6.  View All Events");
            System.out.println("7.  View All Students");
            System.out.println("8.  Create Club");
            System.out.println("9.  View All Clubs");
            System.out.println("10. Generate Report");
            System.out.println("11. View Event History (File)");
            System.out.println("0.  Logout");
            System.out.print("Choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            switch (choice) {
                case 1:  addTechnicalEvent();  break;
                case 2:  addCulturalEvent();   break;
                case 3:  addSportsEvent();     break;
                case 4:  approveEvent();       break;
                case 5:  cancelEvent();        break;
                case 6:  eventService.displayAllEvents(); break;
                case 7:  viewAllStudents();    break;
                case 8:  createClub();         break;
                case 9:  clubService.displayAllClubs(); break;
                case 10: generateReport();     break;
                case 11: viewFileHistory();    break;
                case 0:
                    currentAdmin.logout();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void addTechnicalEvent() {
        System.out.println("\n-- ADD TECHNICAL EVENT --");
        try {
            System.out.print("Title: ");         String title = scanner.nextLine();
            System.out.print("Description: ");   String desc = scanner.nextLine();
            System.out.print("Date (YYYY-MM-DD): "); String date = scanner.nextLine();
            System.out.print("Venue: ");         String venue = scanner.nextLine();
            System.out.print("Max Participants: "); int maxP = Integer.parseInt(scanner.nextLine());
            System.out.print("Budget (Rs): ");   double budget = Double.parseDouble(scanner.nextLine());
            System.out.print("Club ID: ");       int clubId = Integer.parseInt(scanner.nextLine());
            System.out.print("Technology (e.g. Java): "); String tech = scanner.nextLine();
            System.out.print("Has Prize? (y/n): "); boolean prize = scanner.nextLine().equalsIgnoreCase("y");
            double prizeAmt = 0;
            if (prize) { System.out.print("Prize Amount: "); prizeAmt = Double.parseDouble(scanner.nextLine()); }
            System.out.print("Difficulty (BEGINNER/INTERMEDIATE/ADVANCED): "); String diff = scanner.nextLine();

            // Method Overloading: first version of registerEvent()
            eventService.registerEvent(title, desc, date, venue, maxP, budget, clubId,
                                        tech, prize, prizeAmt, diff);
        } catch (BudgetExceededException e) {
            System.out.println("Budget error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addCulturalEvent() {
        System.out.println("\n-- ADD CULTURAL EVENT --");
        try {
            System.out.print("Title: ");        String title = scanner.nextLine();
            System.out.print("Description: ");  String desc = scanner.nextLine();
            System.out.print("Date: ");         String date = scanner.nextLine();
            System.out.print("Venue: ");        String venue = scanner.nextLine();
            System.out.print("Max Participants: "); int maxP = Integer.parseInt(scanner.nextLine());
            System.out.print("Budget: ");       double budget = Double.parseDouble(scanner.nextLine());
            System.out.print("Club ID: ");      int clubId = Integer.parseInt(scanner.nextLine());
            System.out.print("Category (DANCE/MUSIC/DRAMA/ART): "); String cat = scanner.nextLine();
            System.out.print("Has Ticket? (y/n): "); boolean ticket = scanner.nextLine().equalsIgnoreCase("y");
            double ticketPrice = 0;
            if (ticket) { System.out.print("Ticket Price: "); ticketPrice = Double.parseDouble(scanner.nextLine()); }
            System.out.print("Chief Guest: "); String guest = scanner.nextLine();

            // Method Overloading: second version of registerEvent()
            eventService.registerEvent(title, desc, date, venue, maxP, budget, clubId,
                                        cat, ticket, ticketPrice, guest, true);
        } catch (BudgetExceededException e) {
            System.out.println("Budget error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addSportsEvent() {
        System.out.println("\n-- ADD SPORTS EVENT --");
        try {
            System.out.print("Title: ");        String title = scanner.nextLine();
            System.out.print("Description: ");  String desc = scanner.nextLine();
            System.out.print("Date: ");         String date = scanner.nextLine();
            System.out.print("Venue: ");        String venue = scanner.nextLine();
            System.out.print("Max Participants: "); int maxP = Integer.parseInt(scanner.nextLine());
            System.out.print("Budget: ");       double budget = Double.parseDouble(scanner.nextLine());
            System.out.print("Club ID: ");      int clubId = Integer.parseInt(scanner.nextLine());
            System.out.print("Sport Name: ");   String sport = scanner.nextLine();
            System.out.print("Format (INDIVIDUAL/TEAM): "); String fmt = scanner.nextLine();
            System.out.print("Team Size: ");    int size = Integer.parseInt(scanner.nextLine());
            System.out.print("Referee: ");      String ref = scanner.nextLine();

            // Method Overloading: third version of registerEvent()
            eventService.registerEvent(title, desc, date, venue, maxP, budget, clubId,
                                        sport, fmt, size, ref, 0);
        } catch (BudgetExceededException e) {
            System.out.println("Budget error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void approveEvent() {
        System.out.print("Enter Event ID to approve: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            eventService.approveEvent(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        }
    }

    private void cancelEvent() {
        System.out.print("Enter Event ID to cancel: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            eventService.cancelEvent(id);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.");
        }
    }

    private void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();
        System.out.println("\n--- ALL STUDENTS ---");
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("Total: " + students.size());
    }

    private void createClub() {
        System.out.println("\n-- CREATE CLUB --");
        try {
            System.out.print("Club Name: ");    String name = scanner.nextLine();
            System.out.print("Description: ");  String desc = scanner.nextLine();
            System.out.print("Category (TECHNICAL/CULTURAL/SPORTS): "); String cat = scanner.nextLine();
            System.out.print("President User ID: "); int presId = Integer.parseInt(scanner.nextLine());
            clubService.createClub(name, desc, cat, presId);
        } catch (UniversitySystemException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void generateReport() {
        String report = eventService.generateReport();
        System.out.println(report);
        System.out.println("[Report also saved to data/reports.txt]");
    }

    private void viewFileHistory() {
        List<String> history = util.FileHandler.readEventHistory();
        System.out.println("\n--- EVENT HISTORY (from file) ---");
        if (history.isEmpty()) {
            System.out.println("No history recorded.");
            return;
        }
        for (String h : history) {
            System.out.println(h);
        }
    }
}
