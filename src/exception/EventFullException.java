package exception;

public class EventFullException extends UniversitySystemException {
    public EventFullException(String eventTitle) {
        super("Event '" + eventTitle + "' is full. No more registrations allowed.");
    }
}
