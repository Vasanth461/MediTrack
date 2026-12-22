package com.vasanth.learntrack.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class DateUtil {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    private DateUtil() {
        // Utility class
    }

    public static boolean isFutureDate(LocalDateTime dateTime) {
        return dateTime != null && dateTime.isAfter(LocalDateTime.now());
    }

    public static String formatDate(LocalDateTime dateTime) {
        if (dateTime == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }

        return dateTime.format(FORMATTER);
    }

    public static LocalDateTime parseDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Date cannot be empty");
        }

        return LocalDateTime.parse(date, FORMATTER);
    }

    public static void validateAppointmentDate(LocalDateTime dateTime) {
        if (!isFutureDate(dateTime)) {
            throw new IllegalArgumentException(
                    "Appointment date must be in the future");
        }
    }
}
