package com.oceanview.resort.dao;

import com.oceanview.resort.model.Reservation;

import java.util.List;
import java.util.Optional;

/**
 * Data access for reservations (file-based or DB).
 */
public interface ReservationRepository {

    Reservation save(Reservation reservation);

    Optional<Reservation> findByReservationNumber(String reservationNumber);

    List<Reservation> findAll();

    /** Reservations with status ACTIVE only. */
    List<Reservation> findAllActive();
}
