<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sample JSP Page</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 50px;
        }
        .container {
            border: 1px solid #ccc;
            padding: 20px;
            border-radius: 5px;
            max-width: 500px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome to Sample JSP!</h1>
        <p>Current Date and Time: <%= new java.util.Date() %></p>
        
        <%
            String name = request.getParameter("name");
            if (name != null && !name.isEmpty()) {
        %>
            <p>Hello, <%= name %>!</p>
        <%
            } else {
        %>
            <p>Hello, Guest!</p>
        <%
            }
        %>
        
        <form method="get">
            <label for="name">Enter your name:</label>
            <input type="text" id="name" name="name" required>
            <button type="submit">Submit</button>
        </form>
    </div>
</body>
</html>
