package com.jgranados.examenfinal.ayd2.refactored.service;

import com.jgranados.examenfinal.ayd2.refactored.channel.NotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.exception.InvalidNotificationException;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;
import java.util.List;

public class NotificationChannelRegistry {

    private final List<NotificationChannel> channels;

    public NotificationChannelRegistry(List<NotificationChannel> channels) {
        this.channels = channels;
    }

    public NotificationChannel getChannel(NotificationChannelType type) {
        return channels.stream()
                .filter(channel -> channel.getType() == type)
                .findFirst()
                .orElseThrow(() -> new InvalidNotificationException("Unsupported channel: " + type));
    }
}
