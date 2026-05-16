package com.jgranados.examenfinal.ayd2.refactored.format;

public class AlertNotificationFormatter implements NotificationFormatter {

    private static final String FORMAT = "alert";

    @Override
    public boolean supports(String format) {
        return FORMAT.equalsIgnoreCase(format);
    }

    @Override
    public String format(String message) {
        return "[ALERT] " + message + " - Action required!";
    }
}
