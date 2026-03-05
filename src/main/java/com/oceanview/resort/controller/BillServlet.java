package com.oceanview.resort.controller;

import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.service.ReservationService;
import com.oceanview.resort.service.ReservationServiceImpl;
import com.oceanview.resort.util.DateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

/**
 * GET: show form or display bill for a reservation (nights × rate = total).
 */
@WebServlet("/bill")
public class BillServlet extends HttpServlet {
    private final ReservationService reservationService = new ReservationServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String reservationNumber = req.getParameter("reservationNumber");
        if (reservationNumber != null && !reservationNumber.isBlank()) {
            Optional<Reservation> opt = reservationService.getByReservationNumber(reservationNumber.trim());
            if (opt.isPresent()) {
                Reservation r = opt.get();
                long nights = DateUtil.nightsBetween(r.getCheckIn(), r.getCheckOut());
                double ratePerNight = r.getRoomType().getRatePerNight();
                double total = nights * ratePerNight;
                req.setAttribute("reservation", r);
                req.setAttribute("nights", nights);
                req.setAttribute("ratePerNight", ratePerNight);
                req.setAttribute("total", total);
                req.setAttribute("found", true);
            } else {
                req.setAttribute("found", false);
                req.setAttribute("searchedNumber", reservationNumber.trim());
            }
        }
        req.getRequestDispatcher("/WEB-INF/bill.jsp").forward(req, resp);
    }
}
