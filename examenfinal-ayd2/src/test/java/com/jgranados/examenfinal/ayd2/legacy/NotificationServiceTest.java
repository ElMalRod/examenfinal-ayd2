package com.jgranados.examenfinal.ayd2.legacy;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

public class NotificationServiceTest {

    private static final String USER_ID = "user123";
    private static final String MESSAGE = "System maintenance tonight";

    @Test
    void sendNotificationShouldSendFormattedAlertEmailAndLogEvent() {
        // Arrange
        NotificationService service = new NotificationService();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            // Act
            service.sendNotification(USER_ID, MESSAGE, "alert");
        } finally {
            System.setOut(originalOut);
        }

        // Assert
        String consoleOutput = output.toString();
        assertTrue(consoleOutput.contains("Sending email to user123@company.com: [ALERT] System maintenance tonight - Action required!"));
        assertTrue(consoleOutput.contains("[LOG] Email sent to user123@company.com with type: alert"));
    }

    @Test
    void sendNotificationShouldSendFormattedReminderEmailAndLogEvent() {
        // Arrange
        NotificationService service = new NotificationService();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            // Act
            service.sendNotification(USER_ID, MESSAGE, "reminder");
        } finally {
            System.setOut(originalOut);
        }

        // Assert
        String consoleOutput = output.toString();
        assertTrue(consoleOutput.contains("Sending email to user123@company.com: [REMINDER] System maintenance tonight - Don't forget!"));
        assertTrue(consoleOutput.contains("[LOG] Email sent to user123@company.com with type: reminder"));
    }

    @Test
    void sendNotificationShouldSendPromotionEmailAndLogEvent() {
        // Arrange
        NotificationService service = new NotificationService();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            // Act
            service.sendNotification(USER_ID, MESSAGE, "promotion");
        } finally {
            System.setOut(originalOut);
        }

        // Assert
        String consoleOutput = output.toString();
        assertTrue(consoleOutput.contains("Sending email to user123@company.com: [PROMO] System maintenance tonight - Limited offer!"));
        assertTrue(consoleOutput.contains("[LOG] Email sent to user123@company.com with type: promotion"));
    }

    @Test
    void sendNotificationShouldSendOriginalMessageWhenTypeIsUnknown() {
        // Arrange
        NotificationService service = new NotificationService();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(output));

        try {
            // Act
            service.sendNotification(USER_ID, MESSAGE, "custom");
        } finally {
            System.setOut(originalOut);
        }

        // Assert
        String consoleOutput = output.toString();
        assertTrue(consoleOutput.contains("Sending email to user123@company.com: System maintenance tonight"));
        assertTrue(consoleOutput.contains("[LOG] Email sent to user123@company.com with type: custom"));
    }

    @Test
    void sendNotificationShouldThrowExceptionWhenMessageIsNull() {
        // Arrange
        NotificationService service = new NotificationService();

        // Act
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.sendNotification(USER_ID, null, "alert")
        );

        // Assert
        assertTrue(exception.getMessage().contains("Message cannot be empty"));
    }

    @Test
    void sendNotificationShouldThrowExceptionWhenMessageIsBlank() {
        // Arrange
        NotificationService service = new NotificationService();

        // Act
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> service.sendNotification(USER_ID, "   ", "alert")
        );

        // Assert
        assertTrue(exception.getMessage().contains("Message cannot be empty"));
    }
}