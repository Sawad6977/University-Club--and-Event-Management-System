package exception;

public class DuplicateRegistrationException extends UniversitySystemException {
    public DuplicateRegistrationException(int studentId, int eventId) {
        super("Student " + studentId + " is already registered for Event " + eventId);
    }
}
