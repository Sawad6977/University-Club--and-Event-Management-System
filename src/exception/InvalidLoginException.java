package exception;

public class InvalidLoginException extends UniversitySystemException {
    public InvalidLoginException() {
        super("Invalid email or password. Please try again.");
    }
}
