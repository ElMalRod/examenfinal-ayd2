package com.jgranados.examenfinal.ayd2.refactored.format;

public class DefaultNotificationFormatter implements NotificationFormatter {

    private static final String DEFAULT_FORMAT = "default";

    @Override
    public boolean supports(String format) {
        return DEFAULT_FORMAT.equalsIgnoreCase(format);
    }

    @Override
    public String format(String message) {
        return message;
    }
}
