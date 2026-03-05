package com.oceanview.resort.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Handles error page: sets user-friendly message from exception or status code.
 */
@WebServlet("/error")
public class ErrorServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String message = (String) req.getAttribute("jakarta.servlet.error.message");
        if (message == null) message = (String) req.getAttribute("javax.servlet.error.message");
        Integer code = (Integer) req.getAttribute("jakarta.servlet.error.status_code");
        if (code == null) code = (Integer) req.getAttribute("javax.servlet.error.status_code");
        if (message == null || message.isBlank()) {
            if (code != null && code == 404) {
                message = "The page you requested was not found.";
            } else {
                message = "An unexpected error occurred. Please try again or return to the dashboard.";
            }
        }
        req.setAttribute("errorMessage", message);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/error.jsp");
        rd.forward(req, resp);
    }
}
