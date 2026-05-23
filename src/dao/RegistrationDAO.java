package dao;

import model.Registration;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    public boolean addRegistration(Registration reg) {
        String sql = "INSERT INTO registrations (registration_id, student_id, event_id, registration_date, status) " +
                     "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, reg.getRegistrationId());
            pstmt.setInt(2, reg.getStudentId());
            pstmt.setInt(3, reg.getEventId());
            pstmt.setString(4, reg.getRegistrationDate());
            pstmt.setString(5, reg.getStatus());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error adding registration: " + e.getMessage());
            return false;
        }
    }

    public boolean isAlreadyRegistered(int studentId, int eventId) {
        String sql = "SELECT COUNT(*) FROM registrations WHERE student_id = ? AND event_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);
            pstmt.setInt(2, eventId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error checking registration: " + e.getMessage());
        }
        return false;
    }

    public List<Registration> getRegistrationsByEvent(int eventId) {
        List<Registration> list = new ArrayList<>();
        String sql = "SELECT * FROM registrations WHERE event_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, eventId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching registrations: " + e.getMessage());
        }
        return list;
    }

    public List<Registration> getRegistrationsByStudent(int studentId) {
        List<Registration> list = new ArrayList<>();
        String sql = "SELECT * FROM registrations WHERE student_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching student registrations: " + e.getMessage());
        }
        return list;
    }

    public boolean updateStatus(int registrationId, String status, String remarks) {
        String sql = "UPDATE registrations SET status = ?, remarks = ? WHERE registration_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, status);
            pstmt.setString(2, remarks);
            pstmt.setInt(3, registrationId);

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error updating registration: " + e.getMessage());
            return false;
        }
    }


    public boolean markAttendance(int registrationId) {
        String sql = "UPDATE registrations SET attended = TRUE WHERE registration_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, registrationId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error marking attendance: " + e.getMessage());
            return false;
        }
    }


    public int getPendingCount() {
        String sql = "SELECT COUNT(*) FROM registrations WHERE status = 'PENDING'";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            System.err.println("[DAO] Error counting pending: " + e.getMessage());
        }
        return 0;
    }

    private Registration mapRow(ResultSet rs) throws SQLException {
        Registration reg = new Registration(
            rs.getInt("registration_id"),
            rs.getInt("student_id"),
            rs.getInt("event_id"),
            rs.getString("registration_date")
        );
        reg.setStatus(rs.getString("status"));
        reg.setAttended(rs.getBoolean("attended"));
        reg.setRemarks(rs.getString("remarks") != null ? rs.getString("remarks") : "");
        return reg;
    }
}
