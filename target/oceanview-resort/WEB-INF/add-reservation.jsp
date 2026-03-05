<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.oceanview.resort.model.RoomType" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add reservation - Ocean View Resort</title>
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
                <a href="${pageContext.request.contextPath}/add-reservation" class="side-link active">Add reservation</a>
                <a href="${pageContext.request.contextPath}/list-reservations" class="side-link">List reservations</a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link">Help</a>
            </nav>
        </aside>
        <main class="main-content">
            <h2>Add new reservation</h2>
            <p class="breadcrumb"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a> &rarr; Add reservation</p>

            <%
            @SuppressWarnings("unchecked")
            List<String> errors = (List<String>) request.getAttribute("errors");
            if (errors != null && !errors.isEmpty()) {
            %>
                <ul class="error-list">
                    <% for (String err : errors) { %>
                        <li><%= err %></li>
                    <% } %>
                </ul>
            <% } %>

            <form action="${pageContext.request.contextPath}/add-reservation" method="post" class="reservation-form card">
            <label for="guestName">Guest name <span class="required">*</span></label>
            <input type="text" id="guestName" name="guestName" value="${guestName}" required maxlength="200">

            <label for="address">Address <span class="required">*</span></label>
            <textarea id="address" name="address" rows="2" required maxlength="500">${address}</textarea>

            <label for="contactNumber">Contact number <span class="required">*</span></label>
            <input type="text" id="contactNumber" name="contactNumber" value="${contactNumber}" required maxlength="50">

            <label for="roomType">Room type <span class="required">*</span></label>
            <select id="roomType" name="roomType" required>
                <option value="">-- Select --</option>
                <%
                RoomType[] roomTypes = (RoomType[]) request.getAttribute("roomTypes");
                String roomTypeParam = (String) request.getAttribute("roomType");
                if (roomTypes != null) {
                    for (RoomType rt : roomTypes) {
                        String sel = (roomTypeParam != null && rt.name().equals(roomTypeParam)) ? " selected" : "";
                %>
                <option value="<%= rt.name() %>"<%= sel %>><%= rt %></option>
                <%   }
                } %>
            </select>

            <label for="checkIn">Check-in date <span class="required">*</span></label>
            <input type="date" id="checkIn" name="checkIn" value="${checkIn}" required>

            <label for="checkOut">Check-out date <span class="required">*</span></label>
            <input type="date" id="checkOut" name="checkOut" value="${checkOut}" required>

            <div class="form-actions">
                <button type="submit">Save reservation</button>
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-cancel">Cancel</a>
            </div>
        </form>
        </main>
    </div>
</body>
</html>
