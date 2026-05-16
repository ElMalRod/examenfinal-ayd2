package com.jgranados.examenfinal.ayd2.refactored.service;

import com.jgranados.examenfinal.ayd2.legacy.external.PushNotificationService;
import com.jgranados.examenfinal.ayd2.legacy.external.ThirdPartySMSProvider;
import com.jgranados.examenfinal.ayd2.refactored.adapter.EmailNotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.adapter.PushNotificationChannelAdapter;
import com.jgranados.examenfinal.ayd2.refactored.adapter.SmsNotificationChannelAdapter;
import com.jgranados.examenfinal.ayd2.refactored.channel.NotificationChannel;
import com.jgranados.examenfinal.ayd2.refactored.format.AlertNotificationFormatter;
import com.jgranados.examenfinal.ayd2.refactored.format.DefaultNotificationFormatter;
import com.jgranados.examenfinal.ayd2.refactored.format.NotificationFormatter;
import com.jgranados.examenfinal.ayd2.refactored.format.NotificationFormattingService;
import com.jgranados.examenfinal.ayd2.refactored.format.PromotionNotificationFormatter;
import com.jgranados.examenfinal.ayd2.refactored.format.ReminderNotificationFormatter;
import java.util.List;

public class RefactoredNotificationServiceFactory {

    private static final String SMS_API_KEY = "sms-api-key";
    private static final String PUSH_APP_KEY = "push-app-key";

    public RefactoredNotificationService create() {
        NotificationFormattingService formattingService = new NotificationFormattingService(createFormatters());
        NotificationChannelRegistry channelRegistry = new NotificationChannelRegistry(createChannels());
        NotificationAuditService auditService = new NotificationAuditService();
        NotificationServiceFacade facade = new NotificationServiceFacade(
                formattingService,
                channelRegistry,
                auditService
        );
        return new RefactoredNotificationService(facade);
    }

    private List<NotificationFormatter> createFormatters() {
        return List.of(
                new DefaultNotificationFormatter(),
                new AlertNotificationFormatter(),
                new ReminderNotificationFormatter(),
                new PromotionNotificationFormatter()
        );
    }

    private List<NotificationChannel> createChannels() {
        return List.of(
                new EmailNotificationChannel(),
                new SmsNotificationChannelAdapter(new ThirdPartySMSProvider(SMS_API_KEY)),
                new PushNotificationChannelAdapter(new PushNotificationService(PUSH_APP_KEY))
        );
    }
}
