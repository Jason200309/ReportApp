package com.mycompany.oop_project;

import java.time.LocalDateTime;

public class MaintenanceReport extends AbstractReport {
    private String maintenanceType;
    private String assignedTechnician;
    private String estimatedCost;
    private String equipmentId;
    
    public MaintenanceReport(String reportId, String title, String description, String location, 
                           String maintenanceType, String assignedTechnician, String estimatedCost,
                           String equipmentId, String status, LocalDateTime reportDate, String adminNotes) {
        super(reportId, title, description, location, status, reportDate, adminNotes);
        this.maintenanceType = maintenanceType;
        this.assignedTechnician = assignedTechnician;
        this.estimatedCost = estimatedCost;
        this.equipmentId = equipmentId;
    }
    
    // Constructor for creating new maintenance reports
    public MaintenanceReport(String title, String description, String location, 
                           String maintenanceType, String equipmentId) {
        super(title, description, location);
        this.maintenanceType = maintenanceType;
        this.assignedTechnician = "Unassigned";
        this.estimatedCost = "To be determined";
        this.equipmentId = equipmentId;
    }
    
    @Override
    public String getReportType() {
        return "Maintenance Report";
    }
    
    @Override
    public String getPriority() {
        // Determine priority based on maintenance type
        switch (maintenanceType.toLowerCase()) {
            case "emergency":
            case "critical":
                return "High";
            case "preventive":
            case "routine":
                return "Medium";
            case "cosmetic":
            case "upgrade":
                return "Low";
            default:
                return "Medium";
        }
    }
    
    @Override
    public String generateSummary() {
        return String.format("Maintenance of type '%s' required for equipment %s at %s. Assigned to: %s", 
                           maintenanceType, equipmentId, getLocation(), assignedTechnician);
    }
    
    // Additional getters specific to MaintenanceReport
    public String getMaintenanceType() { return maintenanceType; }
    public String getAssignedTechnician() { return assignedTechnician; }
    public String getEstimatedCost() { return estimatedCost; }
    public String getEquipmentId() { return equipmentId; }
    
    // Additional setters
    public void setAssignedTechnician(String assignedTechnician) { 
        this.assignedTechnician = assignedTechnician; 
    }
    public void setEstimatedCost(String estimatedCost) { 
        this.estimatedCost = estimatedCost; 
    }
    
    // Override the generateFullReport to include maintenance-specific information
    @Override
    public String generateFullReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== ").append(getReportType()).append(" ===\n");
        report.append("Report ID: ").append(getReportId()).append("\n");
        report.append("Title: ").append(getTitle()).append("\n");
        report.append("Location: ").append(getLocation()).append("\n");
        report.append("Maintenance Type: ").append(maintenanceType).append("\n");
        report.append("Equipment ID: ").append(equipmentId).append("\n");
        report.append("Priority: ").append(getPriority()).append("\n");
        report.append("Status: ").append(getStatus()).append("\n");
        report.append("Date: ").append(getFormattedDate()).append("\n");
        report.append("Assigned Technician: ").append(assignedTechnician).append("\n");
        report.append("Estimated Cost: ").append(estimatedCost).append("\n");
        report.append("Description: ").append(getDescription()).append("\n");
        report.append("Summary: ").append(generateSummary()).append("\n");
        if (!getAdminNotes().isEmpty()) {
            report.append("Admin Notes: ").append(getAdminNotes()).append("\n");
        }
        return report.toString();
    }
}
