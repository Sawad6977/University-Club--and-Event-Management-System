package model;

// Inheritance + Polymorphism: CulturalEvent extends Event
public class CulturalEvent extends Event {

    private String eventCategory;  // DANCE, MUSIC, DRAMA, ART
    private boolean hasTicket;
    private double ticketPrice;
    private String chiefGuest;

    public CulturalEvent(int eventId, String title, String description, String date,
                         String venue, int maxParticipants, double budget, int clubId,
                         String eventCategory, boolean hasTicket, double ticketPrice, String chiefGuest) {
        super(eventId, title, description, date, venue, maxParticipants, budget, clubId);
        this.eventCategory = eventCategory;
        this.hasTicket = hasTicket;
        this.ticketPrice = ticketPrice;
        this.chiefGuest = chiefGuest;
    }

    @Override
    public String getEventType() {
        return "CULTURAL";
    }

    @Override
    public void displayEventDetails() {
        System.out.println("\n--- CULTURAL EVENT ---");
        System.out.println("Title      : " + getTitle());
        System.out.println("Category   : " + eventCategory);
        System.out.println("Date       : " + getDate());
        System.out.println("Venue      : " + getVenue());
        System.out.println("Max Seats  : " + getMaxParticipants());
        System.out.println("Registered : " + getCurrentParticipants());
        System.out.println("Budget     : Rs." + getBudget());
        System.out.println("Has Ticket : " + (hasTicket ? "Yes - Rs." + ticketPrice : "Free Entry"));
        System.out.println("Chief Guest: " + chiefGuest);
        System.out.println("Status     : " + getStatus());
        System.out.println("----------------------\n");
    }

    public String getEventCategory() { return eventCategory; }
    public void setEventCategory(String eventCategory) { this.eventCategory = eventCategory; }

    public boolean isHasTicket() { return hasTicket; }
    public void setHasTicket(boolean hasTicket) { this.hasTicket = hasTicket; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public String getChiefGuest() { return chiefGuest; }
    public void setChiefGuest(String chiefGuest) { this.chiefGuest = chiefGuest; }
}
