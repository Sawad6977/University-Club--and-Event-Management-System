package exception;

// Exception Handling: Custom exceptions

// 1. Base custom exception
public class UniversitySystemException extends Exception {
    public UniversitySystemException(String message) {
        super(message);
    }
    public UniversitySystemException(String message, Throwable cause) {
        super(message, cause);
    }
}
