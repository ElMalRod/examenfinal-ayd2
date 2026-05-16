package com.jgranados.examenfinal.ayd2.refactored.format;

public class ReminderNotificationFormatter implements NotificationFormatter {

    private static final String FORMAT = "reminder";

    @Override
    public boolean supports(String format) {
        return FORMAT.equalsIgnoreCase(format);
    }

    @Override
    public String format(String message) {
        return "[REMINDER] " + message + " - Don't forget!";
    }
}
