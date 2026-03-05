<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.oceanview.resort.model.Reservation" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View reservation - Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header class="app-header">
        <h1 class="logo">Ocean View Resort</h1>
        <p class="welcome">Welcome, <strong>${sessionScope.user}</strong></p>
        <nav class="header-nav">
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-header">Dashboard</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>
        </nav>
    </header>
    <div class="app-layout">
        <aside class="sidebar">
            <nav class="side-nav">
                <a href="${pageContext.request.contextPath}/dashboard" class="side-link">Dashboard</a>
                <a href="${pageContext.request.contextPath}/add-reservation" class="side-link">Add reservation</a>
                <a href="${pageContext.request.contextPath}/list-reservations" class="side-link">List reservations</a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link active">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link">Help</a>
            </nav>
        </aside>
        <main class="main-content">
            <h2>Display reservation details</h2>
        <p class="breadcrumb"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a> &rarr; View reservation</p>

        <%
        Reservation res = (Reservation) request.getAttribute("reservation");
        Boolean found = (Boolean) request.getAttribute("found");
        String searchedNumber = (String) request.getAttribute("searchedNumber");
        String resNumber = res != null ? res.getReservationNumber() : (searchedNumber != null ? searchedNumber : "");
        %>
        <form action="${pageContext.request.contextPath}/view-reservation" method="get" class="search-form">
            <label for="reservationNumber">Reservation number</label>
            <input type="text" id="reservationNumber" name="reservationNumber" value="<%= resNumber %>" placeholder="e.g. RES-1000">
            <button type="submit">View reservation</button>
        </form>

        <% if (request.getAttribute("successMessage") != null) { %>
            <p class="success"><%= request.getAttribute("successMessage") %></p>
        <% } %>
        <% if ("1".equals(request.getParameter("updated"))) { %>
            <p class="success">Reservation updated successfully.</p>
        <% } %>

        <% if (Boolean.TRUE.equals(found) && res != null) { %>
            <section class="reservation-details card">
                <h3>Booking information</h3>
                <% if (res.getStatus() != null && "CANCELLED".equals(res.getStatus().name())) { %>
                    <p class="badge badge-cancelled">Cancelled</p>
                <% } %>
                <table class="details-table">
                    <tr><th>Reservation number</th><td><%= res.getReservationNumber() %></td></tr>
                    <tr><th>Status</th><td><%= res.getStatus() != null ? res.getStatus().name() : "ACTIVE" %></td></tr>
                    <tr><th>Guest name</th><td><%= res.getGuest() != null ? res.getGuest().getName() : "" %></td></tr>
                    <tr><th>Address</th><td><%= res.getGuest() != null ? res.getGuest().getAddress() : "" %></td></tr>
                    <tr><th>Contact number</th><td><%= res.getGuest() != null ? res.getGuest().getContactNumber() : "" %></td></tr>
                    <tr><th>Room type</th><td><%= res.getRoomType() != null ? res.getRoomType() : "" %></td></tr>
                    <tr><th>Check-in</th><td><%= res.getCheckIn() != null ? res.getCheckIn() : "" %></td></tr>
                    <tr><th>Check-out</th><td><%= res.getCheckOut() != null ? res.getCheckOut() : "" %></td></tr>
                </table>
                <p class="form-actions">
                    <a href="${pageContext.request.contextPath}/add-reservation" class="btn btn-primary">Add another reservation</a>
                    <% if (res.getStatus() != null && "ACTIVE".equals(res.getStatus().name())) { %>
                        <a href="${pageContext.request.contextPath}/edit-reservation?reservationNumber=<%= res.getReservationNumber() %>" class="btn btn-edit">Edit</a>
                    <% } %>
                </p>
            </section>
        <% } %>

        <% if (Boolean.FALSE.equals(found)) { %>
            <p class="not-found">No reservation found with number &quot;<%= searchedNumber != null ? searchedNumber : "" %>&quot;. Please check and try again.</p>
        <% } %>
        </main>
    </div>
</body>
</html>
