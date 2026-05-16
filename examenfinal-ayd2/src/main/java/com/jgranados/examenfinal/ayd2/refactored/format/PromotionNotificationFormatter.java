package com.jgranados.examenfinal.ayd2.refactored.format;

public class PromotionNotificationFormatter implements NotificationFormatter {

    private static final String FORMAT = "promotion";

    @Override
    public boolean supports(String format) {
        return FORMAT.equalsIgnoreCase(format);
    }

    @Override
    public String format(String message) {
        return "[PROMO] " + message + " - Limited offer!";
    }
}
