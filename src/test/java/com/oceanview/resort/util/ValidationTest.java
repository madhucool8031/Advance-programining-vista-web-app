package com.oceanview.resort.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    @Nested
    class ValidateReservation {
        private static final String VALID_GUEST = "John Doe";
        private static final String VALID_ADDRESS = "123 Beach Rd, Galle";
        private static final String VALID_CONTACT = "+94771234567";
        private static final String VALID_ROOM = "STANDARD";
        private static final String VALID_CHECK_IN = "2025-03-01";
        private static final String VALID_CHECK_OUT = "2025-03-05";

        @Test
        void validInputs_returnsEmptyList() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT,
                    VALID_ROOM, VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.isEmpty());
        }

        @Test
        void missingGuestName_addsError() {
            List<String> errors = Validation.validateReservation(
                    null, VALID_ADDRESS, VALID_CONTACT, VALID_ROOM, VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Guest name")));

            errors = Validation.validateReservation(
                    "", VALID_ADDRESS, VALID_CONTACT, VALID_ROOM, VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Guest name")));
        }

        @Test
        void missingAddress_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, null, VALID_CONTACT, VALID_ROOM, VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Address")));
        }

        @Test
        void missingContact_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, "  ", VALID_ROOM, VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Contact number")));
        }

        @Test
        void missingRoomType_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, null, VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Room type")));
        }

        @Test
        void invalidRoomType_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, "INVALID_ROOM", VALID_CHECK_IN, VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Invalid room type")));
        }

        @Test
        void validRoomTypes_accepted() {
            for (String room : List.of("STANDARD", "DELUXE", "SUITE", "OCEAN_VIEW")) {
                List<String> errors = Validation.validateReservation(
                        VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, room, VALID_CHECK_IN, VALID_CHECK_OUT);
                assertFalse(errors.stream().anyMatch(e -> e.contains("Room type")), "Room " + room + " should be valid");
            }
        }

        @Test
        void invalidCheckIn_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, VALID_ROOM, "invalid", VALID_CHECK_OUT);
            assertTrue(errors.stream().anyMatch(e -> e.contains("Check-in")));
        }

        @Test
        void invalidCheckOut_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, VALID_ROOM, VALID_CHECK_IN, "not-a-date");
            assertTrue(errors.stream().anyMatch(e -> e.contains("Check-out")));
        }

        @Test
        void checkOutBeforeCheckIn_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, VALID_ROOM,
                    "2025-03-10", "2025-03-05");
            assertTrue(errors.stream().anyMatch(e -> e.contains("after check-in")));
        }

        @Test
        void sameCheckInCheckOut_addsError() {
            List<String> errors = Validation.validateReservation(
                    VALID_GUEST, VALID_ADDRESS, VALID_CONTACT, VALID_ROOM,
                    "2025-03-05", "2025-03-05");
            assertTrue(errors.stream().anyMatch(e -> e.contains("after check-in")));
        }
    }
}
