package dao;

import model.Student;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (user_id, name, email, password, phone, student_id, department, year) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        // JDBC Step 6: try-with-resources auto-closes connection & statement
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // JDBC Step 3: Set parameters
            pstmt.setInt(1, student.getUserId());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getEmail());
            pstmt.setString(4, student.getPassword());
            pstmt.setString(5, student.getPhone());
            pstmt.setString(6, student.getStudentId());
            pstmt.setString(7, student.getDepartment());
            pstmt.setInt(8, student.getYear());

            // JDBC Step 4: Execute
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error adding student: " + e.getMessage());
            return false;
        }
    }
    public Student getStudentByEmail(String email) {
        String sql = "SELECT * FROM students WHERE email = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, email);

            // JDBC Step 4+5: Execute and process ResultSet
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching student by email: " + e.getMessage());
        }
        return null;
    }


    public Student getStudentById(int userId) {
        String sql = "SELECT * FROM students WHERE user_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToStudent(rs);
                }
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching student by ID: " + e.getMessage());
        }
        return null;
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY name";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }

        } catch (SQLException e) {
            System.err.println("[DAO] Error fetching all students: " + e.getMessage());
        }
        return students;
    }


    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET name=?, phone=?, department=?, year=? WHERE user_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getPhone());
            pstmt.setString(3, student.getDepartment());
            pstmt.setInt(4, student.getYear());
            pstmt.setInt(5, student.getUserId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error updating student: " + e.getMessage());
            return false;
        }
    }


    public boolean deleteStudent(int userId) {
        String sql = "DELETE FROM students WHERE user_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, userId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] Error deleting student: " + e.getMessage());
            return false;
        }
    }


    public int getTotalStudentCount() {
        String sql = "SELECT COUNT(*) FROM students";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            System.err.println("[DAO] Error counting students: " + e.getMessage());
        }
        return 0;
    }

    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("user_id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("password"),
            rs.getString("phone"),
            rs.getString("student_id"),
            rs.getString("department"),
            rs.getInt("year")
        );
    }
}
