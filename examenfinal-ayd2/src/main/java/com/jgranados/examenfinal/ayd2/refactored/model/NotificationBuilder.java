package com.jgranados.examenfinal.ayd2.refactored.model;

import com.jgranados.examenfinal.ayd2.refactored.exception.InvalidNotificationException;
import java.util.EnumSet;
import java.util.Optional;
import java.util.Set;

public class NotificationBuilder {

    private static final String DEFAULT_FORMAT = "default";
    private static final String DEFAULT_SUBJECT = "Notification";
    private static final int DEFAULT_PRIORITY = 1;

    private String userId;
    private String message;
    private String format = DEFAULT_FORMAT;
    private String subject = DEFAULT_SUBJECT;
    private int priority = DEFAULT_PRIORITY;
    private final Set<NotificationChannelType> channels = EnumSet.of(NotificationChannelType.EMAIL);

    public NotificationBuilder withUserId(String userId) {
        this.userId = userId;
        return this;
    }

    public NotificationBuilder withMessage(String message) {
        this.message = message;
        return this;
    }

    public NotificationBuilder withFormat(String format) {
        this.format = defaultFormat(format);
        return this;
    }

    public NotificationBuilder withSubject(String subject) {
        this.subject = defaultSubject(subject);
        return this;
    }

    public NotificationBuilder withPriority(int priority) {
        this.priority = priority > 0 ? priority : DEFAULT_PRIORITY;
        return this;
    }

    public NotificationBuilder withChannel(NotificationChannelType channel) {
        if (channel != null) {
            this.channels.add(channel);
        }
        return this;
    }

    public NotificationBuilder withChannels(Set<NotificationChannelType> channels) {
        this.channels.clear();
        Optional.ofNullable(channels)
                .ifPresent(this.channels::addAll);
        return this;
    }

    public Notification build() {
        validateUserId();
        validateMessage();
        validateChannels();
        return new Notification(userId, message, format, subject, priority, channels);
    }

    private String defaultFormat(String format) {
        if (format == null || format.isBlank()) {
            return DEFAULT_FORMAT;
        }
        return format;
    }

    private String defaultSubject(String subject) {
        if (subject == null || subject.isBlank()) {
            return DEFAULT_SUBJECT;
        }
        return subject;
    }

    private void validateUserId() {
        if (userId == null || userId.isBlank()) {
            throw new InvalidNotificationException("User id is required");
        }
    }

    private void validateMessage() {
        if (message == null || message.isBlank()) {
            throw new InvalidNotificationException("Message is required");
        }
    }

    private void validateChannels() {
        if (channels.isEmpty()) {
            throw new InvalidNotificationException("At least one channel is required");
        }
    }
}
