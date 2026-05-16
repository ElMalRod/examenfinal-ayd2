package com.jgranados.examenfinal.ayd2.refactored.adapter;

import com.jgranados.examenfinal.ayd2.legacy.external.PushNotificationService;
import com.jgranados.examenfinal.ayd2.legacy.external.UserDeviceRepository;
import com.jgranados.examenfinal.ayd2.refactored.channel.NotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.exception.MissingContactInformationException;
import com.jgranados.examenfinal.ayd2.refactored.model.Notification;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;
import java.util.Optional;

public class PushNotificationChannelAdapter implements NotificationChannel {

    private final PushNotificationService pushNotificationService;

    public PushNotificationChannelAdapter(PushNotificationService pushNotificationService) {
        this.pushNotificationService = pushNotificationService;
    }

    @Override
    public NotificationChannelType getType() {
        return NotificationChannelType.PUSH;
    }

    @Override
    public void send(Notification notification, String formattedMessage) {
        String deviceToken = Optional.ofNullable(UserDeviceRepository.getDeviceToken(notification.getUserId()))
                .orElseThrow(() -> new MissingContactInformationException("User has not device token"));

        pushNotificationService.sendPush(
                deviceToken,
                notification.getSubject(),
                formattedMessage,
                notification.getPriority()
        );
    }
}
