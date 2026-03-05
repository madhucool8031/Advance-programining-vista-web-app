package com.oceanview.resort.model;

/**
 * Room type with rate per night (LKR).
 */
public enum RoomType {
    STANDARD(15_000),
    DELUXE(25_000),
    SUITE(45_000),
    OCEAN_VIEW(35_000);

    private final double ratePerNight;

    RoomType(double ratePerNight) {
        this.ratePerNight = ratePerNight;
    }

    public double getRatePerNight() {
        return ratePerNight;
    }

    @Override
    public String toString() {
        return name().replace('_', ' ') + " (LKR " + (long) ratePerNight + "/night)";
    }
}
