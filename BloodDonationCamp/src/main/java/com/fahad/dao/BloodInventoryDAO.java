package com.fahad.dao;

import com.fahad.model.BloodInventory;
import com.fahad.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BloodInventoryDAO {

    // Get inventory by blood type
    public BloodInventory getInventoryByBloodType(String bloodType) {
        String sql = "SELECT * FROM blood_inventory WHERE blood_type = ?";
        BloodInventory inventory = null;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodType);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                inventory = new BloodInventory();
                inventory.setInventoryId(rs.getInt("inventory_id"));
                inventory.setBloodType(rs.getString("blood_type"));
                inventory.setUnitsAvailable(rs.getInt("units_available"));
                inventory.setUnitsReserved(rs.getInt("units_reserved"));
                inventory.setExpiryDate(rs.getString("expiry_date"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return inventory;
    }

    // Get all blood inventory
    public List<BloodInventory> getAllInventory() {
        String sql = "SELECT * FROM blood_inventory";
        List<BloodInventory> inventories = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                BloodInventory inventory = new BloodInventory();
                inventory.setInventoryId(rs.getInt("inventory_id"));
                inventory.setBloodType(rs.getString("blood_type"));
                inventory.setUnitsAvailable(rs.getInt("units_available"));
                inventory.setUnitsReserved(rs.getInt("units_reserved"));
                inventory.setExpiryDate(rs.getString("expiry_date"));
                inventories.add(inventory);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return inventories;
    }

    // Add units to inventory
    public boolean addUnits(String bloodType, int units) {
        String sql = "UPDATE blood_inventory SET units_available = units_available + ? WHERE blood_type = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, units);
            ps.setString(2, bloodType);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Remove units from inventory
    public boolean removeUnits(String bloodType, int units) {
        String sql = "UPDATE blood_inventory SET units_available = units_available - ? WHERE blood_type = ? AND units_available >= ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, units);
            ps.setString(2, bloodType);
            ps.setInt(3, units);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Reserve units
    public boolean reserveUnits(String bloodType, int units) {
        String sql = "UPDATE blood_inventory SET units_reserved = units_reserved + ?, units_available = units_available - ? WHERE blood_type = ? AND units_available >= ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, units);
            ps.setInt(2, units);
            ps.setString(3, bloodType);
            ps.setInt(4, units);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Release reserved units
    public boolean releaseReservedUnits(String bloodType, int units) {
        String sql = "UPDATE blood_inventory SET units_reserved = units_reserved - ?, units_available = units_available + ? WHERE blood_type = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, units);
            ps.setInt(2, units);
            ps.setString(3, bloodType);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Check blood availability
    public boolean isBloodAvailable(String bloodType, int units) {
        String sql = "SELECT units_available FROM blood_inventory WHERE blood_type = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, bloodType);
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("units_available") >= units;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return false;
    }
}
