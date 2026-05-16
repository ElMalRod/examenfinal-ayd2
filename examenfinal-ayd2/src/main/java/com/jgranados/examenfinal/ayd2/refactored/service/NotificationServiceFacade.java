package com.jgranados.examenfinal.ayd2.refactored.service;

import com.jgranados.examenfinal.ayd2.refactored.channel.NotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.format.NotificationFormattingService;
import com.jgranados.examenfinal.ayd2.refactored.model.Notification;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;

public class NotificationServiceFacade {

    private final NotificationFormattingService formattingService;
    private final NotificationChannelRegistry channelRegistry;
    private final NotificationAuditService auditService;

    public NotificationServiceFacade(
            NotificationFormattingService formattingService,
            NotificationChannelRegistry channelRegistry,
            NotificationAuditService auditService
    ) {
        this.formattingService = formattingService;
        this.channelRegistry = channelRegistry;
        this.auditService = auditService;
    }

    public void send(Notification notification) {
        String formattedMessage = formattingService.format(notification.getFormat(), notification.getMessage());
        for (NotificationChannelType channelType : notification.getChannels()) {
            NotificationChannel channel = channelRegistry.getChannel(channelType);
            channel.send(notification, formattedMessage);
            auditService.log(notification, channelType);
        }
    }
}
