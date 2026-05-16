package com.jgranados.examenfinal.ayd2.refactored.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Notification {

    private final String userId;
    private final String message;
    private final String format;
    private final String subject;
    private final int priority;
    private final Set<NotificationChannelType> channels;

    public Notification(
            String userId,
            String message,
            String format,
            String subject,
            int priority,
            Set<NotificationChannelType> channels
    ) {
        this.userId = userId;
        this.message = message;
        this.format = format;
        this.subject = subject;
        this.priority = priority;
        this.channels = Collections.unmodifiableSet(new HashSet<>(channels));
    }

    public String getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public String getFormat() {
        return format;
    }

    public String getSubject() {
        return subject;
    }

    public int getPriority() {
        return priority;
    }

    public Set<NotificationChannelType> getChannels() {
        return channels;
    }
}
