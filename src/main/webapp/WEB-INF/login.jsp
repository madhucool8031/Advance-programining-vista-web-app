<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body class="login-page">
    <div class="login-box">
        <h1>Ocean View Resort</h1>
        <p class="subtitle">Reservation System — Galle</p>
        <h2>Sign in</h2>

        <% Object error = request.getAttribute("error"); %>
        <% if (error != null && !error.toString().isEmpty()) { %>
            <p class="error"><%= error %></p>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" value="${username != null ? username : ''}" required autofocus>

            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Login</button>
        </form>
        <p class="hint">Default: admin / admin</p>
    </div>
</body>
</html>
