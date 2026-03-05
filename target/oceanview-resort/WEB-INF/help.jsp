<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Help - Ocean View Resort</title>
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
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link active">Help</a>
            </nav>
        </aside>
        <main class="main-content">
        <div class="help-content">
        <h2>Help &mdash; Reservation system guidelines</h2>
        <p class="breadcrumb"><a href="${pageContext.request.contextPath}/dashboard">Dashboard</a> &rarr; Help</p>
        <p>Use this guide to operate the Ocean View Resort reservation system.</p>

        <section class="help-section">
            <h3>1. Login</h3>
            <p>Open the application and enter your username and password. Contact your administrator if you do not have an account. After a successful login you will see the main menu (Dashboard).</p>
        </section>

        <section class="help-section">
            <h3>2. Add new reservation</h3>
            <p>From the Dashboard, click <strong>Add new reservation</strong>. Fill in:</p>
            <ul>
                <li>Guest name, address, and contact number</li>
                <li>Room type (Standard, Deluxe, Suite, or Ocean View)</li>
                <li>Check-in and check-out dates (check-out must be after check-in)</li>
            </ul>
            <p>Click <strong>Save reservation</strong>. The system will assign a unique reservation number and show the booking details. You can then add another reservation or return to the Dashboard.</p>
        </section>

        <section class="help-section">
            <h3>3. List reservations</h3>
            <p>From the Dashboard, click <strong>List reservations</strong> to see all active bookings in a table. You can <strong>View</strong> details, <strong>Edit</strong> a reservation (guest or dates), or <strong>Cancel</strong> it. Cancelled reservations are no longer shown in the list but can still be looked up by reservation number.</p>
        </section>

        <section class="help-section">
            <h3>4. Display reservation details</h3>
            <p>From the Dashboard, click <strong>View reservation</strong>. Enter the reservation number (e.g. RES-1000) and click <strong>View reservation</strong>. The full booking information will be shown, including status (Active or Cancelled). For active reservations you can use the <strong>Edit</strong> button to change details.</p>
        </section>

        <section class="help-section">
            <h3>5. Calculate and print bill</h3>
            <p>From the Dashboard, click <strong>Calculate &amp; print bill</strong>. Enter the reservation number and click <strong>Calculate bill</strong>. The bill shows the number of nights, room rate per night, and total amount in LKR. Use the <strong>Print bill</strong> button to print the bill using your browser’s print dialog.</p>
        </section>

        <section class="help-section">
            <h3>6. Logout / Exit system</h3>
            <p>When you are finished, click <strong>Logout</strong> in the top-right corner (or use the Logout link from any page). This safely ends your session. You can return to the login page and sign in again later.</p>
        </section>

        <p class="help-footer">For technical support, contact your system administrator.</p>
        </div>
        </main>
    </div>
</body>
</html>
