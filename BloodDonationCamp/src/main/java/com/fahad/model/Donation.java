package com.fahad.model;

import java.time.LocalDateTime;

public class Donation {
    private int donationId;
    private int donorId;
    private LocalDateTime donationDate;
    private String bloodType;
    private int unitsDonated;
    private String status;
    private String notes;
    private String hospitalName;
    private LocalDateTime createdAt;

    // Constructors
    public Donation() {}

    public Donation(int donorId, String bloodType, int unitsDonated, String status, String hospitalName) {
        this.donorId = donorId;
        this.bloodType = bloodType;
        this.unitsDonated = unitsDonated;
        this.status = status;
        this.hospitalName = hospitalName;
    }

    // Getters and Setters
    public int getDonationId() { return donationId; }
    public void setDonationId(int donationId) { this.donationId = donationId; }

    public int getDonorId() { return donorId; }
    public void setDonorId(int donorId) { this.donorId = donorId; }

    public LocalDateTime getDonationDate() { return donationDate; }
    public void setDonationDate(LocalDateTime donationDate) { this.donationDate = donationDate; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public int getUnitsDonated() { return unitsDonated; }
    public void setUnitsDonated(int unitsDonated) { this.unitsDonated = unitsDonated; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
