<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.oceanview.resort.model.Reservation" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Calculate &amp; print bill - Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <%
    Reservation reservation = (Reservation) request.getAttribute("reservation");
    Boolean found = (Boolean) request.getAttribute("found");
    Long nights = (Long) request.getAttribute("nights");
    Double ratePerNight = (Double) request.getAttribute("ratePerNight");
    Double total = (Double) request.getAttribute("total");
    String searchedNumber = (String) request.getAttribute("searchedNumber");
    NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
    String rateStr = ratePerNight != null ? nf.format(ratePerNight.longValue()) : "";
    String totalStr = total != null ? nf.format(total.longValue()) : "";
    String resNumber = reservation != null ? reservation.getReservationNumber() : (searchedNumber != null ? searchedNumber : "");
    %>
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
                <a href="${pageContext.request.contextPath}/list-reservations" class="side-link">List reservations</a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link active">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link">Help</a>
            </nav>
        </aside>
        <main class="main-content">
            <h2>Calculate and print bill</h2>
        <p class="breadcrumb no-print"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a> &rarr; Bill</p>

        <form action="${pageContext.request.contextPath}/bill" method="get" class="search-form no-print">
            <label for="reservationNumber">Reservation number</label>
            <input type="text" id="reservationNumber" name="reservationNumber" value="<%= resNumber %>" placeholder="e.g. RES-1000">
            <button type="submit">Calculate bill</button>
        </form>

        <% if (Boolean.TRUE.equals(found) && reservation != null) { %>
            <section class="bill-details card" id="bill-content">
                <h3>Ocean View Resort &mdash; Bill</h3>
                <p class="bill-meta">Reservation: <%= reservation.getReservationNumber() %> &nbsp;|&nbsp; Guest: <%= reservation.getGuest() != null ? reservation.getGuest().getName() : "" %></p>
                <table class="bill-table">
                    <tr><th>Description</th><th>Details</th></tr>
                    <tr><td>Check-in</td><td><%= reservation.getCheckIn() %></td></tr>
                    <tr><td>Check-out</td><td><%= reservation.getCheckOut() %></td></tr>
                    <tr><td>Number of nights</td><td><%= nights != null ? nights : 0 %></td></tr>
                    <tr><td>Room type</td><td><%= reservation.getRoomType() != null ? reservation.getRoomType().name() : "" %></td></tr>
                    <tr><td>Rate per night (LKR)</td><td><%= rateStr %></td></tr>
                    <tr><td class="total-row">Total (LKR)</td><td class="total-row"><strong><%= totalStr %></strong></td></tr>
                </table>
                <p class="no-print"><button type="button" onclick="window.print()" class="btn-print">Print bill</button></p>
            </section>
        <% } %>

        <% if (Boolean.FALSE.equals(found)) { %>
            <p class="not-found">No reservation found with number &quot;<%= searchedNumber != null ? searchedNumber : "" %>&quot;. Please check and try again.</p>
        <% } %>
        </main>
    </div>
    <script>
        document.addEventListener('DOMContentLoaded', function() {
            var printBtn = document.querySelector('.btn-print');
            if (printBtn) printBtn.focus();
        });
    </script>
</body>
</html>
