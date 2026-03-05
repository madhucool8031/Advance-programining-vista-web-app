package com.oceanview.resort.controller;

import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.service.ReservationService;
import com.oceanview.resort.service.ReservationServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/**
 * GET: show form or display reservation by reservation number.
 */
@WebServlet("/view-reservation")
public class ViewReservationServlet extends HttpServlet {
    private final ReservationService reservationService = new ReservationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reservationNumber = req.getParameter("reservationNumber");
        if (reservationNumber != null && !reservationNumber.isBlank()) {
            Optional<Reservation> opt = reservationService.getByReservationNumber(reservationNumber.trim());
            if (opt.isPresent()) {
                req.setAttribute("reservation", opt.get());
                req.setAttribute("found", true);
            } else {
                req.setAttribute("found", false);
                req.setAttribute("searchedNumber", reservationNumber.trim());
            }
        }
        if (req.getParameter("added") != null) {
            req.setAttribute("successMessage", "Reservation added successfully.");
        }
        req.getRequestDispatcher("/WEB-INF/view-reservation.jsp").forward(req, resp);
    }
}
