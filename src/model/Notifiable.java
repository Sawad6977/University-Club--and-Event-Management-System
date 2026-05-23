package model;

// Second Interface concept
public interface Notifiable {
    void sendNotification(String message);
    java.util.List<String> getNotifications();
    void clearNotifications();
}
