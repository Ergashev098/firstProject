<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="uz.pdp.dars7.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login");
        return;
    }
%>
<html>
<head>
    <title>Xush kelibsiz</title>
    <style>
        body { font-family: Arial; max-width: 600px; margin: 50px auto; padding: 20px; }
        .user-info { background: #f8f9fa; padding: 20px; border-radius: 5px; margin-bottom: 20px; }
    </style>
</head>
<body>
<h1>Xush kelibsiz, <%= user.getFirstName() %> <%= user.getLastName() %>!</h1>

<div class="user-info">
    <h3>Foydalanuvchi ma'lumotlari:</h3>
    <p><strong>ID:</strong> <%= user.getId() %></p>
    <p><strong>Ism:</strong> <%= user.getFirstName() %></p>
    <p><strong>Familiya:</strong> <%= user.getLastName() %></p>
    <p><strong>Username:</strong> <%= user.getUsername() %></p>
    <p><strong>Email:</strong> <%= user.getEmail() %></p>
</div>

<p><a href="logout">Chiqish</a></p>
</body>
</html>