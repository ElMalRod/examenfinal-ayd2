package com.jgranados.examenfinal.ayd2.refactored.format;

public interface NotificationFormatter {

    boolean supports(String format);

    String format(String message);
}
