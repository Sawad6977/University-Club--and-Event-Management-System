package dao;

import model.Club;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClubDAO {

    public boolean addClub(Club club) {
        String sql = "INSERT INTO clubs (club_id, club_name, description, category, president_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, club.getClubId());
            pstmt.setString(2, club.getClubName());
            pstmt.setString(3, club.getDescription());
            pstmt.setString(4, club.getCategory());
            pstmt.setInt(5, club.getPresidentId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error adding club: " + e.getMessage());
            return false;
        }
    }

    public Club getClubById(int clubId) {
        String sql = "SELECT * FROM clubs WHERE club_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clubId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching club: " + e.getMessage());
        }
        return null;
    }

    public List<Club> getAllClubs() {
        List<Club> clubs = new ArrayList<>();
        String sql = "SELECT * FROM clubs ORDER BY club_name";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) clubs.add(mapRow(rs));

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching clubs: " + e.getMessage());
        }
        return clubs;
    }

    public boolean addMember(int clubId, int studentId) {
        String sql = "INSERT INTO club_members (club_id, student_id) VALUES (?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clubId);
            pstmt.setInt(2, studentId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error adding club member: " + e.getMessage());
            return false;
        }
    }

    public boolean isMember(int clubId, int studentId) {
        String sql = "SELECT COUNT(*) FROM club_members WHERE club_id = ? AND student_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clubId);
            pstmt.setInt(2, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error checking membership: " + e.getMessage());
        }
        return false;
    }

    public int getMemberCount(int clubId) {
        String sql = "SELECT COUNT(*) FROM club_members WHERE club_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clubId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error counting members: " + e.getMessage());
        }
        return 0;
    }

    private Club mapRow(ResultSet rs) throws SQLException {
        return new Club(
            rs.getInt("club_id"),
            rs.getString("club_name"),
            rs.getString("description"),
            rs.getString("category"),
            rs.getInt("president_id")
        );
    }
}
