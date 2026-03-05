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
import java.util.List;

/**
 * Lists all active reservations for staff.
 */
@WebServlet("/list-reservations")
public class ListReservationsServlet extends HttpServlet {
    private final ReservationService reservationService = new ReservationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Reservation> active = reservationService.getActiveReservations();
            req.setAttribute("reservations", active);
            req.getRequestDispatcher("/WEB-INF/list-reservations.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("errorMessage", "Unable to load reservations. Please try again.");
            req.getRequestDispatcher("/WEB-INF/error.jsp").forward(req, resp);
        }
    }
}
