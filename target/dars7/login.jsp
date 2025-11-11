<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Kirish</title>
    <style>
        body { font-family: Arial; max-width: 400px; margin: 50px auto; padding: 20px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; }
        input { width: 100%; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
        button { background: #28a745; color: white; padding: 10px 20px; border: none; border-radius: 4px; cursor: pointer; width: 100%; }
        .error { color: red; margin-bottom: 15px; }
    </style>
</head>
<body>
<h2>Tizimga kirish</h2>

<% if (request.getAttribute("error") != null) { %>
<div class="error"><%= request.getAttribute("error") %></div>
<% } %>

<form method="post">
    <div class="form-group">
        <label>Username: <input type="text" name="username" required></label>
    </div>
    <div class="form-group">
        <label>Parol: <input type="password" name="password" required></label>
    </div>
    <button type="submit">Kirish</button>
</form>

<p><a href="register">Hisobingiz yo'qmi? Ro'yxatdan o'ting</a></p>
</body>
</html>