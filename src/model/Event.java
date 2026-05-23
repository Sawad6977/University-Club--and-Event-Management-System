package model;

import java.util.ArrayList;
import java.util.List;

// Abstraction: Abstract Event class
public abstract class Event {

    private int eventId;
    private String title;
    private String description;
    private String date;
    private String venue;
    private int maxParticipants;
    private double budget;
    private String status; // PENDING, APPROVED, CANCELLED
    private int clubId;

    // Static: total participants across all events
    private static int totalParticipants = 0;

    // Final: max allowed budget
    public static final double MAX_BUDGET = 100000.0;

    // ArrayList to store registered student IDs
    private List<Integer> registeredStudentIds;

    // Constructor with 'this'
    public Event(int eventId, String title, String description, String date,
                 String venue, int maxParticipants, double budget, int clubId) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.date = date;
        this.venue = venue;
        this.maxParticipants = maxParticipants;
        this.budget = budget;
        this.status = "PENDING";
        this.clubId = clubId;
        this.registeredStudentIds = new ArrayList<>();
    }

    // Abstract methods - must be overridden
    public abstract String getEventType();
    public abstract void displayEventDetails();

    // Common method - register a student
    public boolean registerStudent(int studentId) {
        if (registeredStudentIds.size() >= maxParticipants) {
            System.out.println("Event is full! Max participants: " + maxParticipants);
            return false;
        }
        if (registeredStudentIds.contains(studentId)) {
            System.out.println("Student already registered!");
            return false;
        }
        registeredStudentIds.add(studentId);
        totalParticipants++;
        return true;
    }

    public boolean removeStudent(int studentId) {
        boolean removed = registeredStudentIds.remove(Integer.valueOf(studentId));
        if (removed) totalParticipants--;
        return removed;
    }

    public int getCurrentParticipants() {
        return registeredStudentIds.size();
    }

    public boolean isFull() {
        return registeredStudentIds.size() >= maxParticipants;
    }

    // Getters & Setters
    public int getEventId() { return eventId; }
    public void setEventId(int eventId) { this.eventId = eventId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public int getMaxParticipants() { return maxParticipants; }
    public void setMaxParticipants(int maxParticipants) { this.maxParticipants = maxParticipants; }

    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getClubId() { return clubId; }
    public void setClubId(int clubId) { this.clubId = clubId; }

    public List<Integer> getRegisteredStudentIds() { return new ArrayList<>(registeredStudentIds); }

    public static int getTotalParticipants() { return totalParticipants; }
    public static void resetTotalParticipants() { totalParticipants = 0; }

    @Override
    public String toString() {
        return "Event[ID=" + eventId + ", Title=" + title + ", Date=" + date + ", Status=" + status + "]";
    }
}
