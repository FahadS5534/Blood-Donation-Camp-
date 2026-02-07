package com.fahad.model;

import java.time.LocalDateTime;

public class BloodRequest {
    private int requestId;
    private String bloodType;
    private int unitsNeeded;
    private String patientName;
    private String hospitalName;
    private String urgency;
    private String status;
    private LocalDateTime requestDate;
    private LocalDateTime createdAt;

    // Constructors
    public BloodRequest() {}

    public BloodRequest(String bloodType, int unitsNeeded, String patientName, String hospitalName, String urgency) {
        this.bloodType = bloodType;
        this.unitsNeeded = unitsNeeded;
        this.patientName = patientName;
        this.hospitalName = hospitalName;
        this.urgency = urgency;
        this.status = "Open";
    }

    // Getters and Setters
    public int getRequestId() { return requestId; }
    public void setRequestId(int requestId) { this.requestId = requestId; }

    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }

    public int getUnitsNeeded() { return unitsNeeded; }
    public void setUnitsNeeded(int unitsNeeded) { this.unitsNeeded = unitsNeeded; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getUrgency() { return urgency; }
    public void setUrgency(String urgency) { this.urgency = urgency; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDateTime requestDate) { this.requestDate = requestDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
