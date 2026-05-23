package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * File Handling utility class
 * Covers: File I/O, BufferedReader, BufferedWriter, Exception handling with files
 */
public class FileHandler {

    private static final String EVENT_LOG_FILE  = "data/event_history.txt";
    private static final String REPORT_FILE     = "data/reports.txt";
    private static final String BACKUP_FILE     = "data/backup.txt";

    // Ensure data directory exists
    static {
        new File("data").mkdirs();
    }

    /**
     * Write a log entry to event history file
     */
    public static void logEvent(String logEntry) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(EVENT_LOG_FILE, true))) {
            writer.write(logEntry);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("[FILE] Error writing log: " + e.getMessage());
        }
    }

    /**
     * Read all event history logs
     */
    public static List<String> readEventHistory() {
        List<String> history = new ArrayList<>();
        File file = new File(EVENT_LOG_FILE);

        if (!file.exists()) {
            System.out.println("[FILE] No history file found.");
            return history;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            System.err.println("[FILE] Error reading history: " + e.getMessage());
        }
        return history;
    }

    /**
     * Save report to file
     */
    public static void saveReport(String reportContent) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(REPORT_FILE, false))) {
            writer.println(reportContent);
            System.out.println("[FILE] Report saved to " + REPORT_FILE);
        } catch (IOException e) {
            System.err.println("[FILE] Error saving report: " + e.getMessage());
        }
    }

    /**
     * Backup data to file
     */
    public static void backupData(String data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BACKUP_FILE))) {
            oos.writeObject(data);
            System.out.println("[FILE] Backup saved.");
        } catch (IOException e) {
            System.err.println("[FILE] Backup error: " + e.getMessage());
        }
    }

    /**
     * Clear log file
     */
    public static void clearLogs() {
        try (PrintWriter writer = new PrintWriter(EVENT_LOG_FILE)) {
            writer.print("");
            System.out.println("[FILE] Logs cleared.");
        } catch (IOException e) {
            System.err.println("[FILE] Error clearing logs: " + e.getMessage());
        }
    }
}
