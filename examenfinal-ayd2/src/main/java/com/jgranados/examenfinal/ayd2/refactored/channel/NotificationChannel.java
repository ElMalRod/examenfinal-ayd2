package com.jgranados.examenfinal.ayd2.refactored.channel;

import com.jgranados.examenfinal.ayd2.refactored.model.Notification;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;

public interface NotificationChannel {

    NotificationChannelType getType();

    void send(Notification notification, String formattedMessage);
}
