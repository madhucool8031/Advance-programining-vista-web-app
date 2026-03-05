package com.oceanview.resort.controller;

import com.oceanview.resort.service.ReservationService;
import com.oceanview.resort.service.ReservationServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Cancels a reservation (sets status to CANCELLED).
 */
@WebServlet("/cancel-reservation")
public class CancelReservationServlet extends HttpServlet {
    private final ReservationService reservationService = new ReservationServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reservationNumber = req.getParameter("reservationNumber");
        if (reservationNumber == null || reservationNumber.isBlank()) {
            resp.sendRedirect(req.getContextPath() + "/list-reservations?error=missing");
            return;
        }
        try {
            boolean cancelled = reservationService.cancelReservation(reservationNumber.trim());
            if (cancelled) {
                resp.sendRedirect(req.getContextPath() + "/list-reservations?cancelled=1");
            } else {
                resp.sendRedirect(req.getContextPath() + "/list-reservations?error=notfound");
            }
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/list-reservations?error=server");
        }
    }
}
