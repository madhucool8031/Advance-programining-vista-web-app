package com.oceanview.resort.service;

import com.oceanview.resort.model.Reservation;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for reservation operations.
 */
public interface ReservationService {

    Reservation addReservation(Reservation reservation);

    Optional<Reservation> getByReservationNumber(String reservationNumber);

    List<Reservation> getAllReservations();

    List<Reservation> getActiveReservations();

    boolean cancelReservation(String reservationNumber);

    Reservation updateReservation(Reservation reservation);
}
