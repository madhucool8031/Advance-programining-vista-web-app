package com.oceanview.resort.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

/**
 * Date parsing, formatting, and night calculation for reservations.
 */
public final class DateUtil {
    public static final String ISO_DATE = "yyyy-MM-dd";

    private DateUtil() {
    }

    /**
     * Parses a date string in ISO format (yyyy-MM-dd).
     */
    public static LocalDate parse(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr.trim());
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /**
     * Formats a date as yyyy-MM-dd.
     */
    public static String format(LocalDate date) {
        return date == null ? "" : date.toString();
    }

    /**
     * Number of nights between check-in and check-out (inclusive of check-out day is optional).
     * Standard: nights = checkOut - checkIn (exclusive of last day).
     */
    public static long nightsBetween(LocalDate checkIn, LocalDate checkOut) {
        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }
}
