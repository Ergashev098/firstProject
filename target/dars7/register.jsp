<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Ro'yxatdan o'tish</title>
    <style>
        body { font-family: Arial; max-width: 500px; margin: 50px auto; padding: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; }
        input { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        button { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .error { color: red; margin-bottom: 15px; }
        .success { color: green; margin-bottom: 15px; }
    </style>
</head>
<body>
<h2>Ro'yxatdan o'tish</h2>

<% if (request.getAttribute("error") != null) { %>
<div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<% if (request.getAttribute("success") != null) { %>
<div class="success"><%= request.getAttribute("success") %></div>
<% } %>

<form method="post">
    <div class="form-group">
        <label>Ism: <input type="text" name="firstName" required></label>
    </div>
    <div class="form-group">
        <label>Familiya: <input type="text" name="lastName" required></label>
    </div>
    <div class="form-group">
        <label>Username: <input type="text" name="username" required></label>
    </div>
    <div class="form-group">
        <label>Email: <input type="email" name="email" required></label>
    </div>
    <div class="form-group">
        <label>Parol: <input type="password" name="password" required></label>
    </div>
    <div class="form-group">
        <label>Parolni takrorlang: <input type="password" name="repassword" required></label>
    </div>
    <button type="submit">Ro'yxatdan o'tish</button>
</form>

<p><a href="login">Hisobingiz bormi? Kirish</a></p>
</body>
</html>