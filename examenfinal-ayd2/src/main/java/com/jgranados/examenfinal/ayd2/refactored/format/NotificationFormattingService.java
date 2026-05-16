package com.jgranados.examenfinal.ayd2.refactored.format;

import com.jgranados.examenfinal.ayd2.refactored.exception.InvalidNotificationException;
import java.util.List;
import java.util.Optional;

public class NotificationFormattingService {

    private final List<NotificationFormatter> formatters;

    public NotificationFormattingService(List<NotificationFormatter> formatters) {
        this.formatters = formatters;
    }

    public String format(String format, String message) {
        return findFormatter(format)
                .map(formatter -> formatter.format(message))
                .orElseThrow(() -> new InvalidNotificationException("Unsupported format: " + format));
    }

    private Optional<NotificationFormatter> findFormatter(String format) {
        return formatters.stream()
                .filter(formatter -> formatter.supports(format))
                .findFirst();
    }
}
