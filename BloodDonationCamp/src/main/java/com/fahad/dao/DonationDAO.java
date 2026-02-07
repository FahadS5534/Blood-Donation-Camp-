package com.fahad.dao;

import com.fahad.model.Donation;
import com.fahad.util.DBConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DonationDAO {

    // Record a new donation
    public boolean recordDonation(Donation donation) {
        String sql = "INSERT INTO donations (donor_id, blood_type, units_donated, status, hospital_name, notes) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donation.getDonorId());
            ps.setString(2, donation.getBloodType());
            ps.setInt(3, donation.getUnitsDonated());
            ps.setString(4, donation.getStatus());
            ps.setString(5, donation.getHospitalName());
            ps.setString(6, donation.getNotes());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get donation by ID
    public Donation getDonationById(int donationId) {
        String sql = "SELECT * FROM donations WHERE donation_id = ?";
        Donation donation = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donationId);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                donation = new Donation();
                donation.setDonationId(rs.getInt("donation_id"));
                donation.setDonorId(rs.getInt("donor_id"));
                donation.setDonationDate(rs.getTimestamp("donation_date").toLocalDateTime());
                donation.setBloodType(rs.getString("blood_type"));
                donation.setUnitsDonated(rs.getInt("units_donated"));
                donation.setStatus(rs.getString("status"));
                donation.setNotes(rs.getString("notes"));
                donation.setHospitalName(rs.getString("hospital_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donation;
    }

    // Get all donations by donor ID
    public List<Donation> getDonationsByDonor(int donorId) {
        String sql = "SELECT * FROM donations WHERE donor_id = ? ORDER BY donation_date DESC";
        List<Donation> donations = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, donorId);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Donation donation = new Donation();
                donation.setDonationId(rs.getInt("donation_id"));
                donation.setDonorId(rs.getInt("donor_id"));
                donation.setDonationDate(rs.getTimestamp("donation_date").toLocalDateTime());
                donation.setBloodType(rs.getString("blood_type"));
                donation.setUnitsDonated(rs.getInt("units_donated"));
                donation.setStatus(rs.getString("status"));
                donation.setHospitalName(rs.getString("hospital_name"));
                donations.add(donation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donations;
    }

    // Get all completed donations by blood type
    public List<Donation> getDonationsByBloodType(String bloodType) {
        String sql = "SELECT * FROM donations WHERE blood_type = ? AND status = 'Completed' ORDER BY donation_date DESC";
        List<Donation> donations = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodType);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Donation donation = new Donation();
                donation.setDonationId(rs.getInt("donation_id"));
                donation.setDonorId(rs.getInt("donor_id"));
                donation.setBloodType(rs.getString("blood_type"));
                donation.setUnitsDonated(rs.getInt("units_donated"));
                donation.setStatus(rs.getString("status"));
                donations.add(donation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donations;
    }

    // Get total units donated by blood type
    public int getTotalUnitsByBloodType(String bloodType) {
        String sql = "SELECT SUM(units_donated) as total FROM donations WHERE blood_type = ? AND status = 'Completed'";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodType);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return 0;
    }

    // Update donation status
    public boolean updateDonationStatus(int donationId, String status) {
        String sql = "UPDATE donations SET status = ? WHERE donation_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, donationId);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get all pending donations
    public List<Donation> getPendingDonations() {
        String sql = "SELECT * FROM donations WHERE status = 'Pending' ORDER BY donation_date DESC";
        List<Donation> donations = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Donation donation = new Donation();
                donation.setDonationId(rs.getInt("donation_id"));
                donation.setDonorId(rs.getInt("donor_id"));
                donation.setBloodType(rs.getString("blood_type"));
                donation.setUnitsDonated(rs.getInt("units_donated"));
                donation.setStatus(rs.getString("status"));
                donations.add(donation);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return donations;
    }
}
