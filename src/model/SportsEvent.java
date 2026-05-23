package model;

// Inheritance + Polymorphism: SportsEvent extends Event
public class SportsEvent extends Event {

    private String sportName;
    private String format;       // INDIVIDUAL, TEAM
    private int teamSize;
    private String referee;

    public SportsEvent(int eventId, String title, String description, String date,
                       String venue, int maxParticipants, double budget, int clubId,
                       String sportName, String format, int teamSize, String referee) {
        super(eventId, title, description, date, venue, maxParticipants, budget, clubId);
        this.sportName = sportName;
        this.format = format;
        this.teamSize = teamSize;
        this.referee = referee;
    }

    @Override
    public String getEventType() {
        return "SPORTS";
    }

    @Override
    public void displayEventDetails() {
        System.out.println("\n--- SPORTS EVENT ---");
        System.out.println("Title      : " + getTitle());
        System.out.println("Sport      : " + sportName);
        System.out.println("Format     : " + format);
        System.out.println("Team Size  : " + teamSize);
        System.out.println("Date       : " + getDate());
        System.out.println("Venue      : " + getVenue());
        System.out.println("Referee    : " + referee);
        System.out.println("Max Seats  : " + getMaxParticipants());
        System.out.println("Registered : " + getCurrentParticipants());
        System.out.println("Budget     : Rs." + getBudget());
        System.out.println("Status     : " + getStatus());
        System.out.println("--------------------\n");
    }

    public String getSportName() { return sportName; }
    public void setSportName(String sportName) { this.sportName = sportName; }

    public String getFormat() { return format; }
    public void setFormat(String format) { this.format = format; }

    public int getTeamSize() { return teamSize; }
    public void setTeamSize(int teamSize) { this.teamSize = teamSize; }

    public String getReferee() { return referee; }
    public void setReferee(String referee) { this.referee = referee; }
}
