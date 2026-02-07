<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Welcome - Blood Donation System</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        
        .welcome-container {
            background: white;
            padding: 50px;
            border-radius: 15px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
            text-align: center;
            max-width: 500px;
        }
        
        .welcome-container h1 {
            font-size: 40px;
            color: #667eea;
            margin-bottom: 20px;
        }
        
        .welcome-container p {
            color: #666;
            font-size: 18px;
            line-height: 1.6;
            margin-bottom: 30px;
        }
        
        .button-group {
            display: flex;
            gap: 15px;
            justify-content: center;
        }
        
        a {
            display: inline-block;
            padding: 15px 30px;
            border-radius: 5px;
            text-decoration: none;
            font-weight: 600;
            font-size: 16px;
            transition: transform 0.2s;
        }
        
        .btn-login {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }
        
        .btn-register {
            background: #f0f0f0;
            color: #667eea;
            border: 2px solid #667eea;
        }
        
        a:hover {
            transform: translateY(-3px);
        }
        
        .features {
            margin-top: 40px;
            padding-top: 30px;
            border-top: 1px solid #eee;
            text-align: left;
        }
        
        .features h3 {
            color: #333;
            margin-bottom: 15px;
        }
        
        .features ul {
            list-style: none;
            color: #666;
            font-size: 14px;
        }
        
        .features li {
            margin-bottom: 10px;
            padding-left: 20px;
            position: relative;
        }
        
        .features li:before {
            content: "✓";
            position: absolute;
            left: 0;
            color: #667eea;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="welcome-container">
        <h1>🩸 Blood Donation</h1>
        <h2 style="color: #764ba2; font-size: 24px; margin-bottom: 20px;">Management System</h2>
        
        <p>Welcome to our comprehensive blood donation management platform. Help save lives by donating blood today!</p>
        
        <div class="button-group">
            <a href="login" class="btn-login">Login</a>
            <a href="register" class="btn-register">Register</a>
        </div>
        
        <div class="features">
            <h3>Features</h3>
            <ul>
                <li>User Registration & Authentication</li>
                <li>Donor Profile Management</li>
                <li>Blood Donation Recording</li>
                <li>Real-time Blood Inventory</li>
                <li>Blood Request Management</li>
                <li>Secure Data Storage</li>
            </ul>
        </div>
    </div>
</body>
</html>
