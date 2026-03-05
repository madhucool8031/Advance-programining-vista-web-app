package com.oceanview.resort.util;

import com.oceanview.resort.model.Guest;
import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.model.RoomType;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for bill calculation logic: nights × ratePerNight = total.
 */
class BillCalculationTest {

    @Nested
    class CalculateTotal {
        @Test
        void oneNight_standardRoom() {
            long nights = 1;
            double rate = RoomType.STANDARD.getRatePerNight();
            double total = nights * rate;
            assertEquals(15_000, total);
        }

        @Test
        void fiveNights_deluxeRoom() {
            long nights = 5;
            double rate = RoomType.DELUXE.getRatePerNight();
            double total = nights * rate;
            assertEquals(125_000, total);
        }

        @Test
        void threeNights_suite() {
            long nights = 3;
            double rate = RoomType.SUITE.getRatePerNight();
            assertEquals(135_000, nights * rate);
        }

        @Test
        void zeroNights_zeroTotal() {
            assertEquals(0, 0 * RoomType.STANDARD.getRatePerNight());
        }
    }

    @Nested
    class NightsAndRateFromReservation {
        @Test
        void reservationNightsMatchDateUtil() {
            LocalDate checkIn = LocalDate.of(2025, 3, 1);
            LocalDate checkOut = LocalDate.of(2025, 3, 6);
            long nights = DateUtil.nightsBetween(checkIn, checkOut);
            assertEquals(5, nights);
        }

        @Test
        void fullBillCalculation() {
            Guest guest = new Guest("Jane", "Galle", "0771234567");
            Reservation r = new Reservation(
                    "RES-1000", guest, RoomType.OCEAN_VIEW,
                    LocalDate.of(2025, 3, 10), LocalDate.of(2025, 3, 13));
            long nights = DateUtil.nightsBetween(r.getCheckIn(), r.getCheckOut());
            double rate = r.getRoomType().getRatePerNight();
            double total = nights * rate;
            assertEquals(3, nights);
            assertEquals(35_000, rate);
            assertEquals(105_000, total);
        }
    }

    @Nested
    class RoomTypeRates {
        @Test
        void allRatesPositive() {
            for (RoomType rt : RoomType.values()) {
                assertTrue(rt.getRatePerNight() > 0, rt.name() + " should have positive rate");
            }
        }

        @Test
        void expectedRates() {
            assertEquals(15_000, RoomType.STANDARD.getRatePerNight());
            assertEquals(25_000, RoomType.DELUXE.getRatePerNight());
            assertEquals(45_000, RoomType.SUITE.getRatePerNight());
            assertEquals(35_000, RoomType.OCEAN_VIEW.getRatePerNight());
        }
    }
}
