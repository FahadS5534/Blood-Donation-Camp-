package com.fahad.model;

public class BloodInventory {
    private int inventoryId;
    private String bloodType;
    private int unitsAvailable;
    private int unitsReserved;
    private String expiryDate;

    // Constructors
    public BloodInventory() {}

    public BloodInventory(String bloodType, int unitsAvailable) {
        this.bloodType = bloodType;
        this.unitsAvailable = unitsAvailable;
        this.unitsReserved = 0;
    }

    // Getters and Setters
    public int getInventoryId() { return inventoryId; }
    public void setInventoryId(int inventoryId) { this.inventoryId = inventoryId; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public int getUnitsAvailable() { return unitsAvailable; }
    public void setUnitsAvailable(int unitsAvailable) { this.unitsAvailable = unitsAvailable; }

    public int getUnitsReserved() { return unitsReserved; }
    public void setUnitsReserved(int unitsReserved) { this.unitsReserved = unitsReserved; }

    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
}
