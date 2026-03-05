package com.oceanview.resort.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DateUtilTest {

    @Nested
    class Parse {
        @Test
        void validDate_returnsLocalDate() {
            assertEquals(LocalDate.of(2025, 2, 15), DateUtil.parse("2025-02-15"));
            assertEquals(LocalDate.of(2024, 12, 1), DateUtil.parse("2024-12-01"));
        }

        @Test
        void nullOrBlank_returnsNull() {
            assertNull(DateUtil.parse(null));
            assertNull(DateUtil.parse(""));
            assertNull(DateUtil.parse("   "));
        }

        @Test
        void invalidFormat_returnsNull() {
            assertNull(DateUtil.parse("15-02-2025"));
            assertNull(DateUtil.parse("not-a-date"));
            assertNull(DateUtil.parse("2025/02/15"));
        }

        @Test
        void trimmedInput_parsesCorrectly() {
            assertEquals(LocalDate.of(2025, 6, 10), DateUtil.parse("  2025-06-10  "));
        }
    }

    @Nested
    class Format {
        @Test
        void validDate_returnsIsoString() {
            assertEquals("2025-02-15", DateUtil.format(LocalDate.of(2025, 2, 15)));
        }

        @Test
        void null_returnsEmptyString() {
            assertEquals("", DateUtil.format(null));
        }
    }

    @Nested
    class NightsBetween {
        @Test
        void oneNight_returnsOne() {
            LocalDate checkIn = LocalDate.of(2025, 2, 10);
            LocalDate checkOut = LocalDate.of(2025, 2, 11);
            assertEquals(1, DateUtil.nightsBetween(checkIn, checkOut));
        }

        @Test
        void fiveNights_returnsFive() {
            LocalDate checkIn = LocalDate.of(2025, 2, 10);
            LocalDate checkOut = LocalDate.of(2025, 2, 15);
            assertEquals(5, DateUtil.nightsBetween(checkIn, checkOut));
        }

        @Test
        void sameDay_returnsZero() {
            LocalDate d = LocalDate.of(2025, 2, 10);
            assertEquals(0, DateUtil.nightsBetween(d, d));
        }

        @Test
        void checkOutBeforeCheckIn_returnsZero() {
            LocalDate checkIn = LocalDate.of(2025, 2, 15);
            LocalDate checkOut = LocalDate.of(2025, 2, 10);
            assertEquals(0, DateUtil.nightsBetween(checkIn, checkOut));
        }

        @Test
        void nullCheckIn_returnsZero() {
            assertEquals(0, DateUtil.nightsBetween(null, LocalDate.of(2025, 2, 11)));
        }

        @Test
        void nullCheckOut_returnsZero() {
            assertEquals(0, DateUtil.nightsBetween(LocalDate.of(2025, 2, 10), null));
        }

        @Test
        void bothNull_returnsZero() {
            assertEquals(0, DateUtil.nightsBetween(null, null));
        }
    }
}
