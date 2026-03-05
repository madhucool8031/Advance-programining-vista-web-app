package com.oceanview.resort.service;

import com.oceanview.resort.dao.FileReservationRepository;
import com.oceanview.resort.dao.ReservationRepository;
import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.model.ReservationStatus;
import com.oceanview.resort.util.IdGenerator;

import java.util.List;
import java.util.Optional;

/**
 * Service for creating and retrieving reservations.
 */
public class ReservationServiceImpl implements ReservationService {
    private final ReservationRepository repository = new FileReservationRepository();

    @Override
    public Reservation addReservation(Reservation reservation) {
        if (reservation.getReservationNumber() == null || reservation.getReservationNumber().isBlank()) {
            reservation.setReservationNumber(IdGenerator.nextReservationNumber());
        }
        if (reservation.getStatus() == null) {
            reservation.setStatus(ReservationStatus.ACTIVE);
        }
        return repository.save(reservation);
    }

    @Override
    public Optional<Reservation> getByReservationNumber(String reservationNumber) {
        return repository.findByReservationNumber(reservationNumber);
    }

    @Override
    public List<Reservation> getAllReservations() {
        return repository.findAll();
    }

    @Override
    public List<Reservation> getActiveReservations() {
        return repository.findAllActive();
    }

    @Override
    public boolean cancelReservation(String reservationNumber) {
        Optional<Reservation> opt = repository.findByReservationNumber(reservationNumber);
        if (opt.isEmpty()) {
            return false;
        }
        Reservation r = opt.get();
        r.setStatus(ReservationStatus.CANCELLED);
        repository.save(r);
        return true;
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        if (reservation == null || reservation.getReservationNumber() == null) {
            return reservation;
        }
        return repository.save(reservation);
    }
}
