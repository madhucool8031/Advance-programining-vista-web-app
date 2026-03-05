<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Something went wrong - Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <header class="app-header no-print">
        <h1 class="logo">Ocean View Resort</h1>
        <nav class="header-nav">
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-header">Dashboard</a>
            <a href="${pageContext.request.contextPath}/login" class="btn btn-logout">Login</a>
        </nav>
    </header>
    <main class="main-content standalone">
        <div class="error-page card">
            <h2>Something went wrong</h2>
            <p class="error-message"><%= request.getAttribute("errorMessage") != null ? request.getAttribute("errorMessage") : "An unexpected error occurred. Please try again or return to the dashboard." %></p>
            <p><a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">Back to Dashboard</a></p>
        </div>
    </main>
</body>
</html>
