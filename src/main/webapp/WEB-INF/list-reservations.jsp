<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.Reservation" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All reservations - Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header class="app-header no-print">
        <h1 class="logo">Ocean View Resort</h1>
        <p class="welcome">Welcome, <strong>${sessionScope.user}</strong></p>
        <nav class="header-nav">
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-header">Dashboard</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>
        </nav>
    </header>
    <div class="app-layout">
        <aside class="sidebar no-print">
            <nav class="side-nav">
                <a href="${pageContext.request.contextPath}/dashboard" class="side-link">Dashboard</a>
                <a href="${pageContext.request.contextPath}/add-reservation" class="side-link">Add reservation</a>
                <a href="${pageContext.request.contextPath}/list-reservations" class="side-link active">List reservations</a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link">Help</a>
            </nav>
        </aside>
        <main class="main-content">
            <h2>Active reservations</h2>
            <p class="breadcrumb"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a> &rarr; List reservations</p>

            <% if ("1".equals(request.getParameter("cancelled"))) { %>
                <p class="success">Reservation cancelled successfully.</p>
            <% } %>
            <% if ("notfound".equals(request.getParameter("error"))) { %>
                <p class="error-inline">Reservation not found.</p>
            <% } %>
            <% if ("server".equals(request.getParameter("error"))) { %>
                <p class="error-inline">Something went wrong. Please try again.</p>
            <% } %>

            <%
            @SuppressWarnings("unchecked")
            List<Reservation> reservations = (List<Reservation>) request.getAttribute("reservations");
            if (reservations == null || reservations.isEmpty()) {
            %>
                <p class="empty-state">No active reservations. <a href="${pageContext.request.contextPath}/add-reservation">Add one</a>.</p>
            <% } else { %>
                <div class="table-wrap">
                    <table class="data-table">
                        <thead>
                            <tr>
                                <th>Reservation #</th>
                                <th>Guest</th>
                                <th>Room</th>
                                <th>Check-in</th>
                                <th>Check-out</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <% for (Reservation r : reservations) { %>
                                <tr>
                                    <td><strong><%= r.getReservationNumber() %></strong></td>
                                    <td><%= r.getGuest() != null ? r.getGuest().getName() : "" %></td>
                                    <td><%= r.getRoomType() != null ? r.getRoomType().name() : "" %></td>
                                    <td><%= r.getCheckIn() != null ? r.getCheckIn() : "" %></td>
                                    <td><%= r.getCheckOut() != null ? r.getCheckOut() : "" %></td>
                                    <td class="actions">
                                        <a href="${pageContext.request.contextPath}/view-reservation?reservationNumber=<%= r.getReservationNumber() %>" class="btn-sm btn-view">View</a>
                                        <a href="${pageContext.request.contextPath}/edit-reservation?reservationNumber=<%= r.getReservationNumber() %>" class="btn-sm btn-edit">Edit</a>
                                        <form action="${pageContext.request.contextPath}/cancel-reservation" method="post" class="inline-form" onsubmit="return confirm('Cancel this reservation?');">
                                            <input type="hidden" name="reservationNumber" value="<%= r.getReservationNumber() %>">
                                            <button type="submit" class="btn-sm btn-cancel">Cancel</button>
                                        </form>
                                    </td>
                                </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            <% } %>
        </main>
    </div>
</body>
</html>
