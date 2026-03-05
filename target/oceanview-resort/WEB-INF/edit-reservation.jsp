<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.Reservation" %>
<%@ page import="com.oceanview.resort.model.RoomType" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit reservation - Ocean View Resort</title>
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
                <a href="${pageContext.request.contextPath}/list-reservations" class="side-link">List reservations</a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link">Help</a>
            </nav>
        </aside>
        <main class="main-content">
            <%
            Reservation reservation = (Reservation) request.getAttribute("reservation");
            @SuppressWarnings("unchecked")
            List<String> errors = (List<String>) request.getAttribute("errors");
            String guestName = (String) request.getAttribute("guestName");
            String address = (String) request.getAttribute("address");
            String contactNumber = (String) request.getAttribute("contactNumber");
            String roomTypeParam = (String) request.getAttribute("roomType");
            String checkIn = (String) request.getAttribute("checkIn");
            String checkOut = (String) request.getAttribute("checkOut");
            RoomType[] roomTypes = (RoomType[]) request.getAttribute("roomTypes");
            String gName = (guestName != null && !guestName.isEmpty()) ? guestName : (reservation != null && reservation.getGuest() != null ? reservation.getGuest().getName() : "");
            String addr = (address != null && !address.isEmpty()) ? address : (reservation != null && reservation.getGuest() != null ? reservation.getGuest().getAddress() : "");
            String contact = (contactNumber != null && !contactNumber.isEmpty()) ? contactNumber : (reservation != null && reservation.getGuest() != null ? reservation.getGuest().getContactNumber() : "");
            String rType = (roomTypeParam != null && !roomTypeParam.isEmpty()) ? roomTypeParam : (reservation != null && reservation.getRoomType() != null ? reservation.getRoomType().name() : "");
            String cIn = (checkIn != null && !checkIn.isEmpty()) ? checkIn : (reservation != null && reservation.getCheckIn() != null ? reservation.getCheckIn().toString() : "");
            String cOut = (checkOut != null && !checkOut.isEmpty()) ? checkOut : (reservation != null && reservation.getCheckOut() != null ? reservation.getCheckOut().toString() : "");
            %>
            <h2>Edit reservation</h2>
            <p class="breadcrumb"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a> &rarr; <a href="${pageContext.request.contextPath}/list-reservations">List</a> &rarr; Edit <%= reservation != null ? reservation.getReservationNumber() : "" %></p>

            <% if (errors != null && !errors.isEmpty()) { %>
                <ul class="error-list">
                    <% for (String err : errors) { %>
                        <li><%= err %></li>
                    <% } %>
                </ul>
            <% } %>

            <% if (reservation != null) { %>
            <form action="${pageContext.request.contextPath}/edit-reservation" method="post" class="reservation-form card">
                <input type="hidden" name="reservationNumber" value="<%= reservation.getReservationNumber() %>">
                <p class="form-note">Reservation number: <strong><%= reservation.getReservationNumber() %></strong> (cannot be changed)</p>

                <label for="guestName">Guest name <span class="required">*</span></label>
                <input type="text" id="guestName" name="guestName" value="<%= gName %>" required maxlength="200">

                <label for="address">Address <span class="required">*</span></label>
                <textarea id="address" name="address" rows="2" required maxlength="500"><%= addr %></textarea>

                <label for="contactNumber">Contact number <span class="required">*</span></label>
                <input type="text" id="contactNumber" name="contactNumber" value="<%= contact %>" required maxlength="50">

                <label for="roomType">Room type <span class="required">*</span></label>
                <select id="roomType" name="roomType" required>
                    <option value="">-- Select --</option>
                    <% if (roomTypes != null) {
                        for (RoomType rt : roomTypes) {
                            String sel = (rt.name().equals(rType)) ? " selected" : "";
                    %>
                    <option value="<%= rt.name() %>"<%= sel %>><%= rt %></option>
                    <%   }
                    } %>
                </select>

                <label for="checkIn">Check-in date <span class="required">*</span></label>
                <input type="date" id="checkIn" name="checkIn" value="<%= cIn %>" required>

                <label for="checkOut">Check-out date <span class="required">*</span></label>
                <input type="date" id="checkOut" name="checkOut" value="<%= cOut %>" required>

                <div class="form-actions">
                    <button type="submit">Save changes</button>
                    <a href="${pageContext.request.contextPath}/view-reservation?reservationNumber=<%= reservation.getReservationNumber() %>" class="btn btn-cancel">Back to view</a>
                </div>
            </form>
            <% } %>
        </main>
    </div>
</body>
</html>
