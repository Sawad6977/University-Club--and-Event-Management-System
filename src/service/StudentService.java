package service;

import dao.ClubDAO;
import dao.RegistrationDAO;
import dao.StudentDAO;
import exception.InvalidLoginException;
import exception.UniversitySystemException;
import model.Registration;
import model.Student;
import util.FileHandler;
import util.InputValidator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * StudentService - Business Logic for Student operations
 */
public class StudentService {

    private StudentDAO studentDAO = new StudentDAO();
    private RegistrationDAO registrationDAO = new RegistrationDAO();
    private ClubDAO clubDAO = new ClubDAO();

    // In-memory store using ArrayList
    private ArrayList<Student> studentCache = new ArrayList<>();

    // HashMap: email -> Student for fast lookup
    private HashMap<String, Student> studentEmailMap = new HashMap<>();

    private static int nextStudentId = 100;

    /**
     * Register new student
     */
    public Student registerStudent(String name, String email, String password, String phone,
                                   String studentId, String department, int year)
                                   throws UniversitySystemException {

        // Exception Handling: Validate inputs
        if (!InputValidator.isValidEmail(email)) {
            throw new UniversitySystemException("Invalid email format: " + email);
        }
        if (!InputValidator.isValidPassword(password)) {
            throw new UniversitySystemException("Password must be at least 6 characters.");
        }
        if (!InputValidator.isValidPhone(phone)) {
            throw new UniversitySystemException("Phone must be 10 digits.");
        }
        if (!InputValidator.isValidYear(year)) {
            throw new UniversitySystemException("Year must be between 1 and 5.");
        }

        // Check duplicate email
        if (studentDAO.getStudentByEmail(email) != null) {
            throw new UniversitySystemException("Email already registered: " + email);
        }

        Student student = new Student(
            nextStudentId++, name, email, password, phone,
            studentId, department, year
        );

        boolean saved = studentDAO.addStudent(student);
        if (!saved) {
            throw new UniversitySystemException("Failed to save student to database.");
        }

        // Update in-memory cache
        studentCache.add(student);
        studentEmailMap.put(email, student);

        FileHandler.logEvent("Student REGISTERED: " + name + " (" + email + ")");
        System.out.println("Student registered successfully: " + name);
        return student;
    }

    /**
     * Student login
     * Exception Handling: InvalidLoginException
     */
    public Student login(String email, String password) throws InvalidLoginException {
        Student student = null;

        // Check cache first
        if (studentEmailMap.containsKey(email)) {
            student = studentEmailMap.get(email);
        } else {
            student = studentDAO.getStudentByEmail(email);
        }

        if (student == null || !student.login(email, password)) {
            throw new InvalidLoginException();
        }

        System.out.println("Login successful: " + student.getName());
        return student;
    }

    /**
     * Get student participation history
     */
    public List<Registration> getParticipationHistory(int studentId) {
        return registrationDAO.getRegistrationsByStudent(studentId);
    }

    /**
     * Join a club
     */
    public boolean joinClub(int studentId, int clubId) throws UniversitySystemException {
        if (clubDAO.isMember(clubId, studentId)) {
            throw new UniversitySystemException("Student " + studentId + " is already a member of club " + clubId);
        }
        boolean joined = clubDAO.addMember(clubId, studentId);
        if (joined) {
            FileHandler.logEvent("Student " + studentId + " joined Club " + clubId);
        }
        return joined;
    }

    public List<Student> getAllStudents() {
        studentCache = new ArrayList<>(studentDAO.getAllStudents());
        for (Student s : studentCache) {
            studentEmailMap.put(s.getEmail(), s);
        }
        return studentCache;
    }

    public Student getStudentById(int id) {
        // Loop through cache first
        for (Student s : studentCache) {
            if (s.getUserId() == id) return s;
        }
        return studentDAO.getStudentById(id);
    }

    public int getTotalStudents() {
        return studentDAO.getTotalStudentCount();
    }
}
