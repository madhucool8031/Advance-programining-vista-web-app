package com.oceanview.resort.util;

import com.oceanview.resort.model.RoomType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Server-side validation for reservation form.
 */
public final class Validation {

    private Validation() {
    }

    /**
     * Validates reservation form inputs. Returns list of error messages (empty if valid).
     */
    public static List<String> validateReservation(String guestName, String address, String contactNumber,
                                                   String roomTypeStr, String checkInStr, String checkOutStr) {
        List<String> errors = new ArrayList<>();

        if (guestName == null || guestName.isBlank()) {
            errors.add("Guest name is required.");
        }
        if (address == null || address.isBlank()) {
            errors.add("Address is required.");
        }
        if (contactNumber == null || contactNumber.isBlank()) {
            errors.add("Contact number is required.");
        }

        RoomType roomType = null;
        if (roomTypeStr == null || roomTypeStr.isBlank()) {
            errors.add("Room type is required.");
        } else {
            try {
                roomType = RoomType.valueOf(roomTypeStr.trim());
            } catch (IllegalArgumentException e) {
                errors.add("Invalid room type.");
            }
        }

        LocalDate checkIn = DateUtil.parse(checkInStr);
        LocalDate checkOut = DateUtil.parse(checkOutStr);

        if (checkIn == null) {
            errors.add("Check-in date is required and must be in format yyyy-MM-dd.");
        }
        if (checkOut == null) {
            errors.add("Check-out date is required and must be in format yyyy-MM-dd.");
        }
        if (checkIn != null && checkOut != null) {
            if (!checkOut.isAfter(checkIn)) {
                errors.add("Check-out date must be after check-in date.");
            }
        }

        return errors;
    }
}
