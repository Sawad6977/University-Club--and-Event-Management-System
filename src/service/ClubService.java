package service;

import dao.ClubDAO;
import exception.UniversitySystemException;
import model.Club;
import util.FileHandler;

import java.util.ArrayList;
import java.util.List;

public class ClubService {

    private ClubDAO clubDAO = new ClubDAO();
    private ArrayList<Club> clubCache = new ArrayList<>();
    private static int nextClubId = 1;

    public Club createClub(String name, String description, String category, int presidentId)
            throws UniversitySystemException {

        if (name == null || name.trim().isEmpty()) {
            throw new UniversitySystemException("Club name cannot be empty.");
        }

        Club club = new Club(nextClubId++, name, description, category, presidentId);
        boolean saved = clubDAO.addClub(club);
        if (!saved) throw new UniversitySystemException("Failed to save club.");

        clubCache.add(club);
        FileHandler.logEvent("Club CREATED: " + name + " [" + category + "]");
        System.out.println("Club created: " + name);
        return club;
    }

    public List<Club> getAllClubs() {
        clubCache = new ArrayList<>(clubDAO.getAllClubs());
        return clubCache;
    }

    public Club getClubById(int clubId) {
        for (Club c : clubCache) {
            if (c.getClubId() == clubId) return c;
        }
        return clubDAO.getClubById(clubId);
    }

    public int getMemberCount(int clubId) {
        return clubDAO.getMemberCount(clubId);
    }

    /**
     * Display all clubs - uses loop
     */
    public void displayAllClubs() {
        if (clubCache.isEmpty()) {
            getAllClubs();
        }
        if (clubCache.isEmpty()) {
            System.out.println("No clubs found.");
            return;
        }
        for (Club c : clubCache) {
            c.displayClubInfo();
        }
    }
}
