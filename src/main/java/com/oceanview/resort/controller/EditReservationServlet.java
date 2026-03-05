package com.oceanview.resort.controller;

import com.oceanview.resort.model.Guest;
import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.model.ReservationStatus;
import com.oceanview.resort.model.RoomType;
import com.oceanview.resort.service.ReservationService;
import com.oceanview.resort.service.ReservationServiceImpl;
import com.oceanview.resort.util.Validation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * GET: show edit form for reservation. POST: validate and update.
 */
@WebServlet("/edit-reservation")
public class EditReservationServlet extends HttpServlet {
    private final ReservationService reservationService = new ReservationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reservationNumber = req.getParameter("reservationNumber");
        if (reservationNumber == null || reservationNumber.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/list-reservations");
            return;
        }
        Optional<Reservation> opt = reservationService.getByReservationNumber(reservationNumber.trim());
        if (opt.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/view-reservation?reservationNumber="
                    + java.net.URLEncoder.encode(reservationNumber.trim(), "UTF-8"));
            return;
        }
        Reservation r = opt.get();
        if (r.getStatus() != ReservationStatus.ACTIVE) {
            req.setAttribute("errorMessage", "Cancelled reservations cannot be edited.");
            req.getRequestDispatcher("/WEB-INF/error.jsp").forward(req, resp);
            return;
        }
        req.setAttribute("reservation", r);
        req.setAttribute("roomTypes", RoomType.values());
        req.getRequestDispatcher("/WEB-INF/edit-reservation.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reservationNumber = req.getParameter("reservationNumber");
        if (reservationNumber == null || reservationNumber.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/list-reservations");
            return;
        }
        Optional<Reservation> opt = reservationService.getByReservationNumber(reservationNumber.trim());
        if (opt.isEmpty()) {
            resp.sendRedirect(req.getContextPath() + "/list-reservations");
            return;
        }
        Reservation existing = opt.get();
        if (existing.getStatus() != ReservationStatus.ACTIVE) {
            resp.sendRedirect(req.getContextPath() + "/view-reservation?reservationNumber="
                    + java.net.URLEncoder.encode(reservationNumber, "UTF-8"));
            return;
        }

        String guestName = req.getParameter("guestName");
        String address = req.getParameter("address");
        String contactNumber = req.getParameter("contactNumber");
        String roomTypeStr = req.getParameter("roomType");
        String checkInStr = req.getParameter("checkIn");
        String checkOutStr = req.getParameter("checkOut");

        List<String> errors = Validation.validateReservation(guestName, address, contactNumber, roomTypeStr, checkInStr, checkOutStr);
        if (!errors.isEmpty()) {
            req.setAttribute("roomTypes", RoomType.values());
            req.setAttribute("errors", errors);
            req.setAttribute("reservation", existing);
            req.setAttribute("guestName", guestName);
            req.setAttribute("address", address);
            req.setAttribute("contactNumber", contactNumber);
            req.setAttribute("roomType", roomTypeStr);
            req.setAttribute("checkIn", checkInStr);
            req.setAttribute("checkOut", checkOutStr);
            req.getRequestDispatcher("/WEB-INF/edit-reservation.jsp").forward(req, resp);
            return;
        }

        existing.setGuest(new Guest(guestName.trim(), address.trim(), contactNumber.trim()));
        existing.setRoomType(RoomType.valueOf(roomTypeStr.trim()));
        existing.setCheckIn(LocalDate.parse(checkInStr.trim()));
        existing.setCheckOut(LocalDate.parse(checkOutStr.trim()));
        reservationService.updateReservation(existing);

        resp.sendRedirect(req.getContextPath() + "/view-reservation?reservationNumber="
                + java.net.URLEncoder.encode(existing.getReservationNumber(), "UTF-8") + "&updated=1");
    }
}
