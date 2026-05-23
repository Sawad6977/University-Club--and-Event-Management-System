package ui;

import exception.*;
import model.*;
import service.*;

import java.util.List;
import java.util.Scanner;

/**
 * Student Panel - Console UI for student operations
 */
public class StudentPanel {

    private Student currentStudent;
    private StudentService studentService;
    private EventService eventService;
    private ClubService clubService;
    private Scanner scanner;

    public StudentPanel(Student student, StudentService ss, EventService es, ClubService cs, Scanner scanner) {
        this.currentStudent = student;
        this.studentService = ss;
        this.eventService = es;
        this.clubService = cs;
        this.scanner = scanner;
    }

    public void show() {
        currentStudent.showDashboard(); // Polymorphism

        boolean running = true;
        while (running) {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("1. View All Events");
            System.out.println("2. Register for Event");
            System.out.println("3. View My Registrations");
            System.out.println("4. View All Clubs");
            System.out.println("5. Join a Club");
            System.out.println("6. View Notifications");
            System.out.println("7. View My Profile");
            System.out.println("0. Logout");
            System.out.print("Choice: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    viewAllEvents();
                    break;
                case 2:
                    registerForEvent();
                    break;
                case 3:
                    viewMyRegistrations();
                    break;
                case 4:
                    clubService.displayAllClubs();
                    break;
                case 5:
                    joinClub();
                    break;
                case 6:
                    viewNotifications();
                    break;
                case 7:
                    currentStudent.showDashboard();
                    break;
                case 0:
                    currentStudent.logout();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void viewAllEvents() {
        List<Event> events = eventService.getAllEvents();
        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }
        // Polymorphism: each event shows its own details
        for (Event e : events) {
            e.displayEventDetails();
        }
    }

    private void registerForEvent() {
        System.out.print("Enter Event ID to register: ");
        try {
            int eventId = Integer.parseInt(scanner.nextLine().trim());
            Registration reg = eventService.registerStudentForEvent(currentStudent.getUserId(), eventId);
            currentStudent.addRegisteredEvent(eventId);
            currentStudent.sendNotification("You registered for Event ID: " + eventId);
            System.out.println("Registration ID: " + reg.getRegistrationId() + " | Status: " + reg.getStatus());
        } catch (NumberFormatException e) {
            System.out.println("Invalid event ID.");
        } catch (EventFullException e) {
            System.out.println("Registration failed: " + e.getMessage());
        } catch (DuplicateRegistrationException e) {
            System.out.println("Registration failed: " + e.getMessage());
        } catch (UniversitySystemException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }

    private void viewMyRegistrations() {
        List<model.Registration> regs = studentService.getParticipationHistory(currentStudent.getUserId());
        if (regs.isEmpty()) {
            System.out.println("No registrations found.");
            return;
        }
        System.out.println("\n--- YOUR REGISTRATIONS ---");
        for (model.Registration r : regs) {
            System.out.println(r);
        }
    }

    private void joinClub() {
        System.out.print("Enter Club ID to join: ");
        try {
            int clubId = Integer.parseInt(scanner.nextLine().trim());
            boolean joined = studentService.joinClub(currentStudent.getUserId(), clubId);
            if (joined) {
                currentStudent.addJoinedClub(clubId);
                currentStudent.sendNotification("You joined Club ID: " + clubId);
                System.out.println("Successfully joined the club!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid club ID.");
        } catch (UniversitySystemException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void viewNotifications() {
        List<String> notifs = currentStudent.getNotifications();
        if (notifs.isEmpty()) {
            System.out.println("No notifications.");
            return;
        }
        System.out.println("\n--- NOTIFICATIONS ---");
        for (String n : notifs) {
            System.out.println(n);
        }
        currentStudent.clearNotifications();
    }
}
