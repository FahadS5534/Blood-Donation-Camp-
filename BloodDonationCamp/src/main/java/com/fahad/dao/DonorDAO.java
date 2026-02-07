package com.fahad.dao;

import com.fahad.model.Donor;
import com.fahad.util.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DonorDAO {

    // Register a new donor
    public boolean registerDonor(Donor donor) {
        String sql = "INSERT INTO donors (user_id, date_of_birth, blood_type, weight, health_status, is_active) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donor.getUserId());
            ps.setDate(2, java.sql.Date.valueOf(donor.getDateOfBirth()));
            ps.setString(3, donor.getBloodType());
            ps.setDouble(4, donor.getWeight());
            ps.setString(5, donor.getHealthStatus());
            ps.setBoolean(6, donor.isActive());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get donor by ID
    public Donor getDonorById(int donorId) {
        String sql = "SELECT * FROM donors WHERE donor_id = ?";
        Donor donor = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donorId);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                donor = new Donor();
                donor.setDonorId(rs.getInt("donor_id"));
                donor.setUserId(rs.getInt("user_id"));
                donor.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                donor.setBloodType(rs.getString("blood_type"));
                donor.setWeight(rs.getDouble("weight"));
                donor.setHealthStatus(rs.getString("health_status"));
                donor.setLastDonationDate(rs.getDate("last_donation_date") != null ? rs.getDate("last_donation_date").toLocalDate() : null);
                donor.setActive(rs.getBoolean("is_active"));
                donor.setMedicalHistory(rs.getString("medical_history"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donor;
    }

    // Get donor by user ID
    public Donor getDonorByUserId(int userId) {
        String sql = "SELECT * FROM donors WHERE user_id = ?";
        Donor donor = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                donor = new Donor();
                donor.setDonorId(rs.getInt("donor_id"));
                donor.setUserId(rs.getInt("user_id"));
                donor.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                donor.setBloodType(rs.getString("blood_type"));
                donor.setWeight(rs.getDouble("weight"));
                donor.setHealthStatus(rs.getString("health_status"));
                donor.setLastDonationDate(rs.getDate("last_donation_date") != null ? rs.getDate("last_donation_date").toLocalDate() : null);
                donor.setActive(rs.getBoolean("is_active"));
                donor.setMedicalHistory(rs.getString("medical_history"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donor;
    }

    // Get all active donors
    public List<Donor> getAllActiveDonors() {
        String sql = "SELECT * FROM donors WHERE is_active = TRUE";
        List<Donor> donors = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Donor donor = new Donor();
                donor.setDonorId(rs.getInt("donor_id"));
                donor.setUserId(rs.getInt("user_id"));
                donor.setDateOfBirth(rs.getDate("date_of_birth").toLocalDate());
                donor.setBloodType(rs.getString("blood_type"));
                donor.setWeight(rs.getDouble("weight"));
                donor.setHealthStatus(rs.getString("health_status"));
                donor.setLastDonationDate(rs.getDate("last_donation_date") != null ? rs.getDate("last_donation_date").toLocalDate() : null);
                donor.setActive(rs.getBoolean("is_active"));
                donors.add(donor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donors;
    }

    // Get donors by blood type
    public List<Donor> getDonorsByBloodType(String bloodType) {
        String sql = "SELECT * FROM donors WHERE blood_type = ? AND is_active = TRUE";
        List<Donor> donors = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodType);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Donor donor = new Donor();
                donor.setDonorId(rs.getInt("donor_id"));
                donor.setUserId(rs.getInt("user_id"));
                donor.setBloodType(rs.getString("blood_type"));
                donor.setWeight(rs.getDouble("weight"));
                donor.setHealthStatus(rs.getString("health_status"));
                donor.setActive(rs.getBoolean("is_active"));
                donors.add(donor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donors;
    }

    // Update donor
    public boolean updateDonor(Donor donor) {
        String sql = "UPDATE donors SET health_status = ?, last_donation_date = ?, medical_history = ? WHERE donor_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, donor.getHealthStatus());
            ps.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
            ps.setString(3, donor.getMedicalHistory());
            ps.setInt(4, donor.getDonorId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Deactivate donor
    public boolean deactivateDonor(int donorId) {
        String sql = "UPDATE donors SET is_active = FALSE WHERE donor_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donorId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
