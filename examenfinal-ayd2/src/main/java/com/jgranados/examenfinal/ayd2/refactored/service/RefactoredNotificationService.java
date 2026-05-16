package com.jgranados.examenfinal.ayd2.refactored.service;

import com.jgranados.examenfinal.ayd2.refactored.model.Notification;

public class RefactoredNotificationService {

    private final NotificationServiceFacade notificationServiceFacade;

    public RefactoredNotificationService(NotificationServiceFacade notificationServiceFacade) {
        this.notificationServiceFacade = notificationServiceFacade;
    }

    public void send(Notification notification) {
        notificationServiceFacade.send(notification);
    }
}
