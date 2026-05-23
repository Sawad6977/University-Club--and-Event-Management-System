package dao;

import model.*;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public boolean addEvent(Event event) {
        String sql = "INSERT INTO events (event_id, title, description, date, venue, " +
                     "max_participants, budget, status, club_id, event_type) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, event.getEventId());
            pstmt.setString(2, event.getTitle());
            pstmt.setString(3, event.getDescription());
            pstmt.setString(4, event.getDate());
            pstmt.setString(5, event.getVenue());
            pstmt.setInt(6, event.getMaxParticipants());
            pstmt.setDouble(7, event.getBudget());
            pstmt.setString(8, event.getStatus());
            pstmt.setInt(9, event.getClubId());
            pstmt.setString(10, event.getEventType());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error adding event: " + e.getMessage());
            return false;
        }
    }

    public Event getEventById(int eventId) {
        String sql = "SELECT * FROM events WHERE event_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, eventId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToEvent(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching event: " + e.getMessage());
        }
        return null;
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events ORDER BY date";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                events.add(mapResultSetToEvent(rs));
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching events: " + e.getMessage());
        }
        return events;
    }

    public List<Event> getEventsByStatus(String status) {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE status = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, status);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    events.add(mapResultSetToEvent(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching events by status: " + e.getMessage());
        }
        return events;
    }

    public List<Event> getEventsByClub(int clubId) {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE club_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clubId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    events.add(mapResultSetToEvent(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching events by club: " + e.getMessage());
        }
        return events;
    }

    public boolean updateEventStatus(int eventId, String status) {
        String sql = "UPDATE events SET status = ? WHERE event_id = ?";

        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // BEGIN TRANSACTION

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, status);
            pstmt.setInt(2, eventId);
            int rows = pstmt.executeUpdate();
            pstmt.close();

            conn.commit(); // COMMIT TRANSACTION
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error updating event status: " + e.getMessage());
            try {
                if (conn != null) conn.rollback(); // ROLLBACK on error
            } catch (SQLException ex) {
                System.err.println("[DAO] Rollback failed: " + ex.getMessage());
            }
            return false;
        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("[DAO] Error resetting autocommit: " + e.getMessage());
            }
        }
    }


    public boolean deleteEvent(int eventId) {
        String sql = "DELETE FROM events WHERE event_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, eventId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error deleting event: " + e.getMessage());
            return false;
        }
    }

    public int getParticipantCount(int eventId) {
        String sql = "SELECT COUNT(*) FROM registrations WHERE event_id = ? AND status = 'APPROVED'";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, eventId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error counting participants: " + e.getMessage());
        }
        return 0;
    }

    private Event mapResultSetToEvent(ResultSet rs) throws SQLException {
        String type = rs.getString("event_type");

        int eventId         = rs.getInt("event_id");
        String title        = rs.getString("title");
        String description  = rs.getString("description");
        String date         = rs.getString("date");
        String venue        = rs.getString("venue");
        int maxP            = rs.getInt("max_participants");
        double budget       = rs.getDouble("budget");
        int clubId          = rs.getInt("club_id");
        String status       = rs.getString("status");

        Event event;
        if ("CULTURAL".equals(type)) {
            event = new CulturalEvent(eventId, title, description, date, venue, maxP, budget, clubId,
                                      "GENERAL", false, 0.0, "TBD");
        } else if ("SPORTS".equals(type)) {
            event = new SportsEvent(eventId, title, description, date, venue, maxP, budget, clubId,
                                    "General Sport", "INDIVIDUAL", 1, "TBD");
        } else {
            event = new TechnicalEvent(eventId, title, description, date, venue, maxP, budget, clubId,
                                       "General", false, 0.0, "BEGINNER");
        }
        event.setStatus(status);
        return event;
    }
}
