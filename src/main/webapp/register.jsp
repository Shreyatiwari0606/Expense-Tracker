<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration</title>
    <link rel="stylesheet" href="register.css">
    
</head>
<body>
    <div class="container">
        <h2>User Registration</h2>
        <form action="RegisterServlet" method="post">
            <label for="name">Full Name</label>
            <input type="text" name="name" required>

            <label for="email">Email</label>
            <input type="email" name="email" required>

            <label for="password">Password</label>
            <input type="password" name="password" required>

            <button type="submit">Register</button>
        </form>

        <%-- Show message if servlet sends any feedback --%>
        <div class="msg">
            <%= request.getAttribute("error") != null ? request.getAttribute("error") : "" %>
            <%= request.getAttribute("success") != null ? request.getAttribute("success") : "" %>
        </div>
    </div>
</body>
</html>
