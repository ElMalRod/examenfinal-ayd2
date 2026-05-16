package com.jgranados.examenfinal.ayd2.refactored.adapter;

import com.jgranados.examenfinal.ayd2.legacy.external.ThirdPartySMSProvider;
import com.jgranados.examenfinal.ayd2.legacy.external.UserPhoneRepository;
import com.jgranados.examenfinal.ayd2.refactored.channel.NotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.exception.MissingContactInformationException;
import com.jgranados.examenfinal.ayd2.refactored.exception.NotificationDeliveryException;
import com.jgranados.examenfinal.ayd2.refactored.model.Notification;
import com.jgranados.examenfinal.ayd2.refactored.model.NotificationChannelType;
import java.util.Optional;

public class SmsNotificationChannelAdapter implements NotificationChannel {

    private final ThirdPartySMSProvider smsProvider;

    public SmsNotificationChannelAdapter(ThirdPartySMSProvider smsProvider) {
        this.smsProvider = smsProvider;
    }

    @Override
    public NotificationChannelType getType() {
        return NotificationChannelType.SMS;
    }

    @Override
    public void send(Notification notification, String formattedMessage) {
        String phoneNumber = Optional.ofNullable(UserPhoneRepository.getPhoneNumber(notification.getUserId()))
                .orElseThrow(() -> new MissingContactInformationException("User has no phone number"));

        if (!smsProvider.dispatchSMS(phoneNumber, formattedMessage)) {
            throw new NotificationDeliveryException("SMS delivery failed");
        }
    }
}
