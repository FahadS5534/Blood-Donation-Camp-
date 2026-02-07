<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.fahad.model.BloodRequest" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Blood Requests - Blood Donation System</title>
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
        
        input[type="text"],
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
        
        .btn {
            padding: 12px 30px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 5px;
            font-size: 14px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.2s;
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
        
        .urgency-critical {
            color: #dc3545;
            font-weight: 600;
        }
        
        .urgency-high {
            color: #fd7e14;
            font-weight: 600;
        }
        
        .urgency-medium {
            color: #ffc107;
        }
        
        .urgency-low {
            color: #28a745;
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
            <h2>Create Blood Request</h2>
            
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
            
            <form method="POST" action="bloodRequest">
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
                        <label>Units Needed</label>
                        <input type="number" name="units" min="1" required>
                    </div>
                </div>
                
                <div class="form-group">
                    <label>Patient Name</label>
                    <input type="text" name="patientName" required>
                </div>
                
                <div class="form-group">
                    <label>Hospital Name</label>
                    <input type="text" name="hospitalName" required>
                </div>
                
                <div class="form-group">
                    <label>Urgency Level</label>
                    <select name="urgency" required>
                        <option value="Low">Low</option>
                        <option value="Medium" selected>Medium</option>
                        <option value="High">High</option>
                        <option value="Critical">Critical</option>
                    </select>
                </div>
                
                <button type="submit" class="btn">Create Request</button>
            </form>
        </div>
        
        <div class="table-container">
            <h2>Current Blood Requests</h2>
            
            <%
                List<BloodRequest> requests = (List<BloodRequest>) request.getAttribute("bloodRequests");
            %>
            
            <% if (requests != null && !requests.isEmpty()) { %>
                <table>
                    <thead>
                        <tr>
                            <th>Request ID</th>
                            <th>Blood Type</th>
                            <th>Units</th>
                            <th>Patient Name</th>
                            <th>Hospital</th>
                            <th>Urgency</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (BloodRequest req : requests) { %>
                            <tr>
                                <td><%= req.getRequestId() %></td>
                                <td><%= req.getBloodType() %></td>
                                <td><%= req.getUnitsNeeded() %></td>
                                <td><%= req.getPatientName() %></td>
                                <td><%= req.getHospitalName() %></td>
                                <td class="urgency-<%= req.getUrgency().toLowerCase() %>"><%= req.getUrgency() %></td>
                                <td><%= req.getStatus() %></td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <p>No blood requests available.</p>
            <% } %>
        </div>
    </div>
</body>
</html>
