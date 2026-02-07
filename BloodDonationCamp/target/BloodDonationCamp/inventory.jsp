<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fahad.model.BloodInventory" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Blood Inventory - Blood Donation System</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f5f5f5;
        }
        
        .navbar {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            padding: 15px 30px;
            color: white;
            display: flex;
            justify-content: space-between;
            align-items: center;
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }
        
        .navbar h1 {
            font-size: 24px;
            font-weight: 600;
        }
        
        .navbar a {
            color: white;
            text-decoration: none;
            margin-left: 30px;
            font-weight: 500;
        }
        
        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 20px;
        }
        
        .form-container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
            margin-bottom: 30px;
        }
        
        .form-container h2 {
            color: #333;
            margin-bottom: 20px;
        }
        
        .form-group {
            margin-bottom: 15px;
        }
        
        label {
            display: block;
            margin-bottom: 6px;
            color: #555;
            font-weight: 500;
        }
        
        input[type="number"],
        select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
        }
        
        input:focus,
        select:focus {
            outline: none;
            border-color: #667eea;
        }
        
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
        }
        
        .btn-group {
            display: flex;
            gap: 10px;
        }
        
        .btn {
            flex: 1;
            padding: 12px 30px;
            border: none;
            border-radius: 5px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.2s;
        }
        
        .btn-add {
            background: linear-gradient(135deg, #28a745 0%, #20c997 100%);
            color: white;
        }
        
        .btn-remove {
            background: linear-gradient(135deg, #dc3545 0%, #e74c3c 100%);
            color: white;
        }
        
        .btn:hover {
            transform: translateY(-2px);
        }
        
        .success {
            background-color: #d4edda;
            color: #155724;
            padding: 12px;
            border-radius: 5px;
            margin-bottom: 20px;
            border: 1px solid #c3e6cb;
        }
        
        .error {
            background-color: #f8d7da;
            color: #721c24;
            padding: 12px;
            border-radius: 5px;
            margin-bottom: 20px;
            border: 1px solid #f5c6cb;
        }
        
        .table-container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        
        .table-container h2 {
            color: #333;
            margin-bottom: 20px;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
        }
        
        th {
            background-color: #667eea;
            color: white;
            padding: 12px;
            text-align: left;
            font-weight: 600;
        }
        
        td {
            padding: 12px;
            border-bottom: 1px solid #ddd;
            color: #333;
        }
        
        tr:hover {
            background-color: #f5f5f5;
        }
        
        .units-high {
            color: #28a745;
            font-weight: 600;
        }
        
        .units-medium {
            color: #ffc107;
            font-weight: 600;
        }
        
        .units-low {
            color: #dc3545;
            font-weight: 600;
        }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🩸 Blood Donation System</h1>
        <div>
            <a href="dashboard">Dashboard</a>
            <a href="logout">Logout</a>
        </div>
    </div>
    
    <div class="container">
        <div class="form-container">
            <h2>Manage Blood Inventory</h2>
            
            <%
                String success = (String) request.getAttribute("success");
                String error = (String) request.getAttribute("error");
            %>
            
            <% if (success != null) { %>
                <div class="success"><%= success %></div>
            <% } %>
            
            <% if (error != null) { %>
                <div class="error"><%= error %></div>
            <% } %>
            
            <form method="POST" action="inventory">
                <div class="form-row">
                    <div class="form-group">
                        <label>Blood Type</label>
                        <select name="bloodType" required>
                            <option value="">Select Blood Type</option>
                            <option value="O+">O+</option>
                            <option value="O-">O-</option>
                            <option value="A+">A+</option>
                            <option value="A-">A-</option>
                            <option value="B+">B+</option>
                            <option value="B-">B-</option>
                            <option value="AB+">AB+</option>
                            <option value="AB-">AB-</option>
                        </select>
                    </div>
                    
                    <div class="form-group">
                        <label>Number of Units</label>
                        <input type="number" name="units" min="1" required>
                    </div>
                </div>
                
                <div class="btn-group">
                    <button type="submit" name="action" value="add" class="btn btn-add">➕ Add Units</button>
                    <button type="submit" name="action" value="remove" class="btn btn-remove">➖ Remove Units</button>
                </div>
            </form>
        </div>
        
        <div class="table-container">
            <h2>Current Blood Inventory</h2>
            
            <%
                List<BloodInventory> inventories = (List<BloodInventory>) request.getAttribute("inventories");
            %>
            
            <% if (inventories != null && !inventories.isEmpty()) { %>
                <table>
                    <thead>
                        <tr>
                            <th>Blood Type</th>
                            <th>Available Units</th>
                            <th>Reserved Units</th>
                            <th>Total Units</th>
                            <th>Expiry Date</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (BloodInventory inv : inventories) { %>
                            <%
                                int available = inv.getUnitsAvailable();
                                String className = "units-high";
                                if (available < 5) className = "units-low";
                                else if (available < 10) className = "units-medium";
                            %>
                            <tr>
                                <td><strong><%= inv.getBloodType() %></strong></td>
                                <td class="<%= className %>"><%= available %></td>
                                <td><%= inv.getUnitsReserved() %></td>
                                <td><%= available + inv.getUnitsReserved() %></td>
                                <td><%= inv.getExpiryDate() != null ? inv.getExpiryDate() : "N/A" %></td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <p>No inventory data available.</p>
            <% } %>
        </div>
    </div>
</body>
</html>
