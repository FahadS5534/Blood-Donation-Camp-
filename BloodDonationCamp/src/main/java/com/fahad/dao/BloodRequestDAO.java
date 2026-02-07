package com.fahad.dao;

import com.fahad.model.BloodRequest;
import com.fahad.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodRequestDAO {

    // Create a new blood request
    public boolean createRequest(BloodRequest request) {
        String sql = "INSERT INTO blood_requests (blood_type, units_needed, patient_name, hospital_name, urgency, status) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, request.getBloodType());
            ps.setInt(2, request.getUnitsNeeded());
            ps.setString(3, request.getPatientName());
            ps.setString(4, request.getHospitalName());
            ps.setString(5, request.getUrgency());
            ps.setString(6, request.getStatus());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get request by ID
    public BloodRequest getRequestById(int requestId) {
        String sql = "SELECT * FROM blood_requests WHERE request_id = ?";
        BloodRequest request = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, requestId);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                request = new BloodRequest();
                request.setRequestId(rs.getInt("request_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setUnitsNeeded(rs.getInt("units_needed"));
                request.setPatientName(rs.getString("patient_name"));
                request.setHospitalName(rs.getString("hospital_name"));
                request.setUrgency(rs.getString("urgency"));
                request.setStatus(rs.getString("status"));
                request.setRequestDate(rs.getTimestamp("request_date").toLocalDateTime());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return request;
    }

    // Get all open requests
    public List<BloodRequest> getOpenRequests() {
        String sql = "SELECT * FROM blood_requests WHERE status = 'Open' ORDER BY urgency DESC, request_date DESC";
        List<BloodRequest> requests = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodRequest request = new BloodRequest();
                request.setRequestId(rs.getInt("request_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setUnitsNeeded(rs.getInt("units_needed"));
                request.setPatientName(rs.getString("patient_name"));
                request.setHospitalName(rs.getString("hospital_name"));
                request.setUrgency(rs.getString("urgency"));
                request.setStatus(rs.getString("status"));
                request.setRequestDate(rs.getTimestamp("request_date").toLocalDateTime());
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return requests;
    }

    // Get requests by blood type
    public List<BloodRequest> getRequestsByBloodType(String bloodType) {
        String sql = "SELECT * FROM blood_requests WHERE blood_type = ? AND status = 'Open' ORDER BY urgency DESC";
        List<BloodRequest> requests = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodType);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BloodRequest request = new BloodRequest();
                request.setRequestId(rs.getInt("request_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setUnitsNeeded(rs.getInt("units_needed"));
                request.setPatientName(rs.getString("patient_name"));
                request.setHospitalName(rs.getString("hospital_name"));
                request.setUrgency(rs.getString("urgency"));
                request.setStatus(rs.getString("status"));
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return requests;
    }

    // Get all requests
    public List<BloodRequest> getAllRequests() {
        String sql = "SELECT * FROM blood_requests ORDER BY request_date DESC";
        List<BloodRequest> requests = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodRequest request = new BloodRequest();
                request.setRequestId(rs.getInt("request_id"));
                request.setBloodType(rs.getString("blood_type"));
                request.setUnitsNeeded(rs.getInt("units_needed"));
                request.setPatientName(rs.getString("patient_name"));
                request.setHospitalName(rs.getString("hospital_name"));
                request.setUrgency(rs.getString("urgency"));
                request.setStatus(rs.getString("status"));
                request.setRequestDate(rs.getTimestamp("request_date").toLocalDateTime());
                requests.add(request);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return requests;
    }

    // Update request status
    public boolean updateRequestStatus(int requestId, String status) {
        String sql = "UPDATE blood_requests SET status = ? WHERE request_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, requestId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete request
    public boolean deleteRequest(int requestId) {
        String sql = "DELETE FROM blood_requests WHERE request_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, requestId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
