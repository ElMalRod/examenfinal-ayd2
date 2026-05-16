package com.jgranados.examenfinal.ayd2.refactored.service;

import com.jgranados.examenfinal.ayd2.legacy.AuditLogger;
import com.jgranados.examenfinal.ayd2.refactored.model.Notification;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;

public class NotificationAuditService {

    public void log(Notification notification, NotificationChannelType channelType) {
        AuditLogger.log("Notification sent to " + notification.getUserId() + " with channel: " + channelType);
    }
}
