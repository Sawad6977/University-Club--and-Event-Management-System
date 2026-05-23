package service;

import dao.EventDAO;
import dao.RegistrationDAO;
import exception.*;
import model.*;
import util.FileHandler;

import java.time.LocalDate;
import java.util.*;

/**
 * EventService - Business Logic Layer
 * Covers: ArrayList, HashMap, Method Overloading, Exception Handling, Loops & Conditions
 */
public class EventService {

    // ArrayList: store events in memory
    private ArrayList<Event> eventCache = new ArrayList<>();

    // HashMap: event records (eventId -> Event)
    private HashMap<Integer, Event> eventMap = new HashMap<>();

    private EventDAO eventDAO = new EventDAO();
    private RegistrationDAO registrationDAO = new RegistrationDAO();

    // Auto-increment ID
    private static int nextEventId = 1;
    private static int nextRegId = 1;

    // ===================== EVENT CREATION (Method Overloading) =====================

    /**
     * Method Overloading: registerEvent() - 3 versions
     */

    // Overload 1: Register Technical Event
    public Event registerEvent(String title, String description, String date, String venue,
                                int maxP, double budget, int clubId,
                                String technology, boolean hasPrize, double prize, String difficulty)
                                throws BudgetExceededException {

        if (budget > Event.MAX_BUDGET) {
            throw new BudgetExceededException(budget, Event.MAX_BUDGET);
        }

        TechnicalEvent event = new TechnicalEvent(
            nextEventId++, title, description, date, venue, maxP, budget, clubId,
            technology, hasPrize, prize, difficulty
        );

        eventCache.add(event);
        eventMap.put(event.getEventId(), event);
        eventDAO.addEvent(event);
        FileHandler.logEvent("[" + LocalDate.now() + "] Technical Event CREATED: " + title);

        System.out.println("Technical Event created: " + title);
        return event;
    }

    // Overload 2: Register Cultural Event
    public Event registerEvent(String title, String description, String date, String venue,
                                int maxP, double budget, int clubId,
                                String category, boolean hasTicket, double ticketPrice, String chiefGuest,
                                boolean isCultural)  // extra flag to distinguish overload
                                throws BudgetExceededException {

        if (budget > Event.MAX_BUDGET) {
            throw new BudgetExceededException(budget, Event.MAX_BUDGET);
        }

        CulturalEvent event = new CulturalEvent(
            nextEventId++, title, description, date, venue, maxP, budget, clubId,
            category, hasTicket, ticketPrice, chiefGuest
        );

        eventCache.add(event);
        eventMap.put(event.getEventId(), event);
        eventDAO.addEvent(event);
        FileHandler.logEvent("[" + LocalDate.now() + "] Cultural Event CREATED: " + title);

        System.out.println("Cultural Event created: " + title);
        return event;
    }

    // Overload 3: Register Sports Event
    public Event registerEvent(String title, String description, String date, String venue,
                                int maxP, double budget, int clubId,
                                String sportName, String format, int teamSize, String referee,
                                int dummy)  // extra int to distinguish overload
                                throws BudgetExceededException {

        if (budget > Event.MAX_BUDGET) {
            throw new BudgetExceededException(budget, Event.MAX_BUDGET);
        }

        SportsEvent event = new SportsEvent(
            nextEventId++, title, description, date, venue, maxP, budget, clubId,
            sportName, format, teamSize, referee
        );

        eventCache.add(event);
        eventMap.put(event.getEventId(), event);
        eventDAO.addEvent(event);
        FileHandler.logEvent("[" + LocalDate.now() + "] Sports Event CREATED: " + title);

        System.out.println("Sports Event created: " + title);
        return event;
    }

    // ===================== REGISTRATION =====================

    /**
     * Student registers for an event
     * Exception Handling: Multiple custom exceptions
     */
    public Registration registerStudentForEvent(int studentId, int eventId)
            throws EventFullException, DuplicateRegistrationException, UniversitySystemException {

        // Condition: check if event exists
        Event event = getEventById(eventId);
        if (event == null) {
            throw new UniversitySystemException("Event with ID " + eventId + " not found.");
        }

        // Condition: check if event is approved
        if (!"APPROVED".equals(event.getStatus())) {
            throw new UniversitySystemException("Event '" + event.getTitle() + "' is not approved yet.");
        }

        // Exception: check if full
        if (event.isFull()) {
            throw new EventFullException(event.getTitle());
        }

        // Exception: check duplicate
        if (registrationDAO.isAlreadyRegistered(studentId, eventId)) {
            throw new DuplicateRegistrationException(studentId, eventId);
        }

        // Create registration
        Registration reg = new Registration(
            nextRegId++, studentId, eventId, LocalDate.now().toString()
        );

        event.registerStudent(studentId);
        registrationDAO.addRegistration(reg);
        FileHandler.logEvent("[" + LocalDate.now() + "] Student " + studentId + " registered for Event " + eventId);

        System.out.println("Registration successful! ID: " + reg.getRegistrationId());
        return reg;
    }

    /**
     * Admin approves event
     */
    public boolean approveEvent(int eventId) {
        Event event = getEventById(eventId);
        if (event == null) return false;

        event.setStatus("APPROVED");
        eventDAO.updateEventStatus(eventId, "APPROVED");
        FileHandler.logEvent("[" + LocalDate.now() + "] Event APPROVED: " + event.getTitle());
        System.out.println("Event '" + event.getTitle() + "' has been APPROVED.");
        return true;
    }

    /**
     * Admin cancels event
     */
    public boolean cancelEvent(int eventId) {
        Event event = getEventById(eventId);
        if (event == null) return false;

        event.setStatus("CANCELLED");
        eventDAO.updateEventStatus(eventId, "CANCELLED");
        FileHandler.logEvent("[" + LocalDate.now() + "] Event CANCELLED: " + event.getTitle());
        System.out.println("Event '" + event.getTitle() + "' has been CANCELLED.");
        return true;
    }

    // ===================== QUERY METHODS =====================

    public Event getEventById(int eventId) {
        // Check cache first (HashMap lookup)
        if (eventMap.containsKey(eventId)) {
            return eventMap.get(eventId);
        }
        // Fall back to DB
        Event event = eventDAO.getEventById(eventId);
        if (event != null) eventMap.put(eventId, event);
        return event;
    }

    /**
     * Load all events from DB into ArrayList + HashMap
     */
    public List<Event> getAllEvents() {
        eventCache = new ArrayList<>(eventDAO.getAllEvents());

        // Populate HashMap using loop
        for (Event e : eventCache) {
            eventMap.put(e.getEventId(), e);
        }
        return eventCache;
    }

    public List<Event> getApprovedEvents() {
        List<Event> approved = new ArrayList<>();
        // Loop + condition
        for (Event e : eventCache) {
            if ("APPROVED".equals(e.getStatus())) {
                approved.add(e);
            }
        }
        return approved;
    }

    public List<Event> getPendingEvents() {
        List<Event> pending = new ArrayList<>();
        for (Event e : eventCache) {
            if ("PENDING".equals(e.getStatus())) {
                pending.add(e);
            }
        }
        return pending;
    }

    /**
     * Generate summary report - uses HashMap to group by type
     */
    public String generateReport() {
        HashMap<String, Integer> typeCounts = new HashMap<>();
        HashMap<String, Double> typeBudgets = new HashMap<>();

        for (Event e : eventCache) {
            String type = e.getEventType();
            typeCounts.put(type, typeCounts.getOrDefault(type, 0) + 1);
            typeBudgets.put(type, typeBudgets.getOrDefault(type, 0.0) + e.getBudget());
        }

        StringBuilder report = new StringBuilder();
        report.append("========== EVENT REPORT ==========\n");
        report.append("Total Events: ").append(eventCache.size()).append("\n");
        report.append("Total Participants: ").append(Event.getTotalParticipants()).append("\n\n");

        // Loop over HashMap entries
        for (Map.Entry<String, Integer> entry : typeCounts.entrySet()) {
            report.append("Type: ").append(entry.getKey())
                  .append(" | Count: ").append(entry.getValue())
                  .append(" | Budget: Rs.").append(typeBudgets.get(entry.getKey()))
                  .append("\n");
        }

        report.append("==================================\n");
        String result = report.toString();

        // File Handling: save report
        FileHandler.saveReport(result);
        return result;
    }

    /**
     * Display all event details using Polymorphism
     * Each event type displays its own version of displayEventDetails()
     */
    public void displayAllEvents() {
        if (eventCache.isEmpty()) {
            System.out.println("No events available.");
            return;
        }
        // Polymorphism in action: different displayEventDetails() called
        for (Event e : eventCache) {
            e.displayEventDetails(); // polymorphic call
        }
    }
}
