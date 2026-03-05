package com.oceanview.resort.controller;

import com.oceanview.resort.model.Guest;
import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.model.RoomType;
import com.oceanview.resort.service.ReservationService;
import com.oceanview.resort.service.ReservationServiceImpl;
import com.oceanview.resort.util.DateUtil;
import com.oceanview.resort.util.Validation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * GET: show add-reservation form. POST: validate and save reservation.
 */
@WebServlet("/add-reservation")
public class AddReservationServlet extends HttpServlet {
    private final ReservationService reservationService = new ReservationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("roomTypes", RoomType.values());
        req.getRequestDispatcher("/WEB-INF/add-reservation.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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
            req.setAttribute("guestName", guestName);
            req.setAttribute("address", address);
            req.setAttribute("contactNumber", contactNumber);
            req.setAttribute("roomType", roomTypeStr);
            req.setAttribute("checkIn", checkInStr);
            req.setAttribute("checkOut", checkOutStr);
            req.getRequestDispatcher("/WEB-INF/add-reservation.jsp").forward(req, resp);
            return;
        }

        Guest guest = new Guest(guestName.trim(), address.trim(), contactNumber.trim());
        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoomType(RoomType.valueOf(roomTypeStr.trim()));
        reservation.setCheckIn(LocalDate.parse(checkInStr.trim()));
        reservation.setCheckOut(LocalDate.parse(checkOutStr.trim()));

        Reservation saved = reservationService.addReservation(reservation);
        resp.sendRedirect(req.getContextPath() + "/view-reservation?reservationNumber="
                + java.net.URLEncoder.encode(saved.getReservationNumber(), "UTF-8") + "&added=1");
    }
}
