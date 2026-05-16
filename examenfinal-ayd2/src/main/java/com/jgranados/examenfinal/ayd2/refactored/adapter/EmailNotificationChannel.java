package com.jgranados.examenfinal.ayd2.refactored.adapter;

import com.jgranados.examenfinal.ayd2.legacy.EmailSender;
import com.jgranados.examenfinal.ayd2.refactored.channel.NotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.model.Notification;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;

public class EmailNotificationChannel implements NotificationChannel {

    @Override
    public NotificationChannelType getType() {
        return NotificationChannelType.EMAIL;
    }

    @Override
    public void send(Notification notification, String formattedMessage) {
        EmailSender.send(buildEmail(notification.getUserId()), formattedMessage);
    }

    private String buildEmail(String userId) {
        return userId + "@company.com";
    }
}
