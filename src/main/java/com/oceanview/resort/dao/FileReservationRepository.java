package com.oceanview.resort.dao;

import com.oceanview.resort.model.Guest;
import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.model.ReservationStatus;
import com.oceanview.resort.model.RoomType;
import com.oceanview.resort.util.StoragePath;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;

/**
 * Reservation storage in a text file. One line per reservation; pipe-delimited.
 * Format: reservationNumber|guestName|address|contactNumber|roomType|checkIn|checkOut|status
 */
public class FileReservationRepository implements ReservationRepository {
    private static final String DELIM = "|";
    private static final ReentrantLock LOCK = new ReentrantLock();

    @Override
    public Reservation save(Reservation reservation) {
        if (reservation == null || reservation.getReservationNumber() == null) {
            return reservation;
        }
        LOCK.lock();
        try {
            StoragePath.ensureDataDir();
            List<Reservation> all = readAll();
            all.removeIf(r -> reservation.getReservationNumber().equals(r.getReservationNumber()));
            all.add(reservation);
            writeAll(all);
            return reservation;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save reservation", e);
        } finally {
            LOCK.unlock();
        }
    }

    @Override
    public Optional<Reservation> findByReservationNumber(String reservationNumber) {
        if (reservationNumber == null || reservationNumber.isBlank()) {
            return Optional.empty();
        }
        LOCK.lock();
        try {
            return readAll().stream()
                    .filter(r -> reservationNumber.trim().equalsIgnoreCase(r.getReservationNumber()))
                    .findFirst();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read reservations", e);
        } finally {
            LOCK.unlock();
        }
    }

    @Override
    public List<Reservation> findAll() {
        LOCK.lock();
        try {
            return new ArrayList<>(readAll());
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read reservations", e);
        } finally {
            LOCK.unlock();
        }
    }

    @Override
    public List<Reservation> findAllActive() {
        LOCK.lock();
        try {
            List<Reservation> all = readAll();
            all.removeIf(r -> r.getStatus() != ReservationStatus.ACTIVE);
            return all;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read reservations", e);
        } finally {
            LOCK.unlock();
        }
    }

    private List<Reservation> readAll() throws IOException {
        Path file = StoragePath.getReservationsFile();
        if (!Files.exists(file)) {
            return new ArrayList<>();
        }
        List<Reservation> list = new ArrayList<>();
        try (Stream<String> lines = Files.lines(file)) {
            lines.forEach(line -> {
                Reservation r = parseLine(line);
                if (r != null) {
                    list.add(r);
                }
            });
        }
        return list;
    }

    private void writeAll(List<Reservation> all) throws IOException {
        Path file = StoragePath.getReservationsFile();
        StringBuilder sb = new StringBuilder();
        for (Reservation r : all) {
            sb.append(toLine(r)).append("\n");
        }
        Files.writeString(file, sb.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
    }

    private static String toLine(Reservation r) {
        Guest g = r.getGuest();
        return escape(r.getReservationNumber()) + DELIM
                + escape(g != null ? g.getName() : "") + DELIM
                + escape(g != null ? g.getAddress() : "") + DELIM
                + escape(g != null ? g.getContactNumber() : "") + DELIM
                + (r.getRoomType() != null ? r.getRoomType().name() : "") + DELIM
                + (r.getCheckIn() != null ? r.getCheckIn().toString() : "") + DELIM
                + (r.getCheckOut() != null ? r.getCheckOut().toString() : "") + DELIM
                + (r.getStatus() != null ? r.getStatus().name() : ReservationStatus.ACTIVE.name());
    }

    private static Reservation parseLine(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }
        String[] parts = line.split("\\" + DELIM, -1);
        if (parts.length < 7) {
            return null;
        }
        String resNum = parts[0].trim();
        if (resNum.isEmpty()) {
            return null;
        }
        Guest guest = new Guest(
                parts.length > 1 ? parts[1].trim() : "",
                parts.length > 2 ? parts[2].trim() : "",
                parts.length > 3 ? parts[3].trim() : ""
        );
        RoomType roomType = RoomType.STANDARD;
        if (parts.length > 4 && !parts[4].trim().isEmpty()) {
            try {
                roomType = RoomType.valueOf(parts[4].trim());
            } catch (IllegalArgumentException ignored) {
            }
        }
        LocalDate checkIn = parts.length > 5 && !parts[5].trim().isEmpty() ? LocalDate.parse(parts[5].trim()) : null;
        LocalDate checkOut = parts.length > 6 && !parts[6].trim().isEmpty() ? LocalDate.parse(parts[6].trim()) : null;
        ReservationStatus status = ReservationStatus.ACTIVE;
        if (parts.length > 7 && !parts[7].trim().isEmpty()) {
            try {
                status = ReservationStatus.valueOf(parts[7].trim());
            } catch (IllegalArgumentException ignored) {
            }
        }
        return new Reservation(resNum, guest, roomType, checkIn, checkOut, status);
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace(DELIM, " ").replace("\n", " ").trim();
    }
}
