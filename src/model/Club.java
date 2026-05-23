package model;

import java.util.ArrayList;
import java.util.List;


public class Club {

    private int clubId;
    private String clubName;
    private String description;
    private String category;
    private int presidentId;


    public static final int MAX_MEMBERS = 100;


    private static int totalClubs = 0;


    private List<Integer> memberIds;
    private List<Integer> eventIds;


    public Club(int clubId, String clubName, String description, String category, int presidentId) {
        this.clubId = clubId;
        this.clubName = clubName;
        this.description = description;
        this.category = category;
        this.presidentId = presidentId;
        this.memberIds = new ArrayList<>();
        this.eventIds = new ArrayList<>();
        totalClubs++;
    }

    public boolean addMember(int studentId) {
        if (memberIds.size() >= MAX_MEMBERS) {
            System.out.println("Club is full! Max members: " + MAX_MEMBERS);
            return false;
        }
        if (memberIds.contains(studentId)) {
            System.out.println("Student is already a member!");
            return false;
        }
        memberIds.add(studentId);
        return true;
    }

    public boolean removeMember(int studentId) {
        return memberIds.remove(Integer.valueOf(studentId));
    }

    public boolean addEvent(int eventId) {
        if (!eventIds.contains(eventId)) {
            eventIds.add(eventId);
            return true;
        }
        return false;
    }

    public void displayClubInfo() {
        System.out.println("\n--- CLUB INFO ---");
        System.out.println("Club ID    : " + clubId);
        System.out.println("Name       : " + clubName);
        System.out.println("Category   : " + category);
        System.out.println("Description: " + description);
        System.out.println("Members    : " + memberIds.size() + "/" + MAX_MEMBERS);
        System.out.println("Events     : " + eventIds.size());
        System.out.println("-----------------\n");
    }


    public int getClubId() { return clubId; }
    public void setClubId(int clubId) { this.clubId = clubId; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getPresidentId() { return presidentId; }
    public void setPresidentId(int presidentId) { this.presidentId = presidentId; }

    public List<Integer> getMemberIds() { return new ArrayList<>(memberIds); }
    public List<Integer> getEventIds() { return new ArrayList<>(eventIds); }

    public int getMemberCount() { return memberIds.size(); }

    public static int getTotalClubs() { return totalClubs; }
    public static void resetTotalClubs() { totalClubs = 0; }

    @Override
    public String toString() {
        return "Club[ID=" + clubId + ", Name=" + clubName + ", Category=" + category + ", Members=" + memberIds.size() + "]";
    }
}
