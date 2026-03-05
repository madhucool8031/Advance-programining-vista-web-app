<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header class="app-header">
        <h1 class="logo">Ocean View Resort</h1>
        <p class="welcome">Welcome, <strong>${sessionScope.user}</strong></p>
        <nav class="header-nav">
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Exit system</a>
        </nav>
    </header>
    <div class="app-layout">
        <aside class="sidebar">
            <nav class="side-nav">
                <a href="${pageContext.request.contextPath}/dashboard" class="side-link active">Dashboard</a>
                <a href="${pageContext.request.contextPath}/add-reservation" class="side-link">Add reservation</a>
                <a href="${pageContext.request.contextPath}/list-reservations" class="side-link">List reservations</a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="side-link">View reservation</a>
                <a href="${pageContext.request.contextPath}/bill" class="side-link">Bill</a>
                <a href="${pageContext.request.contextPath}/help" class="side-link">Help</a>
            </nav>
        </aside>
        <main class="main-content">
            <h2>Main menu</h2>
            <p class="breadcrumb">Choose an option below</p>
            <div class="menu-cards">
                <a href="${pageContext.request.contextPath}/add-reservation" class="menu-card">
                    <span class="icon">➕</span>
                    <p class="title">Add reservation</p>
                    <p class="desc">Register a new guest and booking</p>
                </a>
                <a href="${pageContext.request.contextPath}/list-reservations" class="menu-card">
                    <span class="icon">📋</span>
                    <p class="title">List reservations</p>
                    <p class="desc">View and manage active bookings</p>
                </a>
                <a href="${pageContext.request.contextPath}/view-reservation" class="menu-card">
                    <span class="icon">🔍</span>
                    <p class="title">View reservation</p>
                    <p class="desc">Look up details by reservation number</p>
                </a>
                <a href="${pageContext.request.contextPath}/bill" class="menu-card">
                    <span class="icon">🧾</span>
                    <p class="title">Calculate &amp; print bill</p>
                    <p class="desc">Generate and print guest bill</p>
                </a>
                <a href="${pageContext.request.contextPath}/help" class="menu-card">
                    <span class="icon">❓</span>
                    <p class="title">Help</p>
                    <p class="desc">Staff guidelines and how to use the system</p>
                </a>
                <a href="${pageContext.request.contextPath}/logout" class="menu-card exit">
                    <span class="icon">🚪</span>
                    <p class="title">Exit system</p>
                    <p class="desc">Logout safely</p>
                </a>
            </div>
        </main>
    </div>
</body>
</html>
