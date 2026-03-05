package com.oceanview.resort.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Reservation entity: unique reservation number, guest, room type, dates, status.
 */
public class Reservation {
    private String reservationNumber;
    private Guest guest;
    private RoomType roomType;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private ReservationStatus status = ReservationStatus.ACTIVE;

    public Reservation() {
    }

    public Reservation(String reservationNumber, Guest guest, RoomType roomType,
                       LocalDate checkIn, LocalDate checkOut) {
        this.reservationNumber = reservationNumber;
        this.guest = guest;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Reservation(String reservationNumber, Guest guest, RoomType roomType,
                       LocalDate checkIn, LocalDate checkOut, ReservationStatus status) {
        this.reservationNumber = reservationNumber;
        this.guest = guest;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.status = status != null ? status : ReservationStatus.ACTIVE;
    }

    public String getReservationNumber() {
        return reservationNumber;
    }

    public void setReservationNumber(String reservationNumber) {
        this.reservationNumber = reservationNumber;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReservationStatus status) {
        this.status = status != null ? status : ReservationStatus.ACTIVE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reservation that = (Reservation) o;
        return Objects.equals(reservationNumber, that.reservationNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reservationNumber);
    }
}
