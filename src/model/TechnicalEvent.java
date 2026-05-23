package model;

// Inheritance + Polymorphism: TechnicalEvent extends Event
public class TechnicalEvent extends Event {

    private String technology;
    private boolean hasPrize;
    private double prizeAmount;
    private String difficultyLevel;


    public TechnicalEvent(int eventId, String title, String description, String date,
                          String venue, int maxParticipants, double budget, int clubId,
                          String technology, boolean hasPrize, double prizeAmount, String difficultyLevel) {
        super(eventId, title, description, date, venue, maxParticipants, budget, clubId);
        this.technology = technology;
        this.hasPrize = hasPrize;
        this.prizeAmount = prizeAmount;
        this.difficultyLevel = difficultyLevel;
    }


    @Override
    public String getEventType() {
        return "TECHNICAL";
    }

    @Override
    public void displayEventDetails() {
        System.out.println("\n--- TECHNICAL EVENT ---");
        System.out.println("Title       : " + getTitle());
        System.out.println("Technology  : " + technology);
        System.out.println("Difficulty  : " + difficultyLevel);
        System.out.println("Date        : " + getDate());
        System.out.println("Venue       : " + getVenue());
        System.out.println("Max Seats   : " + getMaxParticipants());
        System.out.println("Registered  : " + getCurrentParticipants());
        System.out.println("Budget      : Rs." + getBudget());
        System.out.println("Has Prize   : " + (hasPrize ? "Yes - Rs." + prizeAmount : "No"));
        System.out.println("Status      : " + getStatus());
        System.out.println("-----------------------\n");
    }


    public String getTechnology() { return technology; }
    public void setTechnology(String technology) { this.technology = technology; }

    public boolean isHasPrize() { return hasPrize; }
    public void setHasPrize(boolean hasPrize) { this.hasPrize = hasPrize; }

    public double getPrizeAmount() { return prizeAmount; }
    public void setPrizeAmount(double prizeAmount) { this.prizeAmount = prizeAmount; }

    public String getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }
}
