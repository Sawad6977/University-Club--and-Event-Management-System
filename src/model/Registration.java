package model;

// Class & Object: Registration
public class Registration {

    private int registrationId;
    private int studentId;
    private int eventId;
    private String registrationDate;
    private String status;         // PENDING, APPROVED, REJECTED
    private boolean attended;
    private String remarks;

    // Static counter
    private static int totalRegistrations = 0;

    // Constructor
    public Registration(int registrationId, int studentId, int eventId, String registrationDate) {
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.eventId = eventId;
        this.registrationDate = registrationDate;
        this.status = "PENDING";
        this.attended = false;
        this.remarks = "";
        totalRegistrations++;
    }

    public void approve() {
        this.status = "APPROVED";
    }

    public void reject(String reason) {
        this.status = "REJECTED";
        this.remarks = reason;
    }

    public void markAttended() {
        this.attended = true;
    }

    // Getters & Setters
    public int getRegistrationId() { return registrationId; }
    public int getStudentId() { return studentId; }
    public int getEventId() { return eventId; }
    public String getRegistrationDate() { return registrationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isAttended() { return attended; }
    public void setAttended(boolean attended) { this.attended = attended; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public static int getTotalRegistrations() { return totalRegistrations; }
    public static void resetTotalRegistrations() { totalRegistrations = 0; }

    @Override
    public String toString() {
        return "Registration[ID=" + registrationId + ", Student=" + studentId +
               ", Event=" + eventId + ", Status=" + status + "]";
    }
}
