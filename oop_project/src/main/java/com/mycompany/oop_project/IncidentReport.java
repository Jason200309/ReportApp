package com.mycompany.oop_project;

import java.time.LocalDateTime;

public class IncidentReport extends AbstractReport {
    private String incidentType;
    private String studentId;
    private String studentName;
    
    public IncidentReport(String reportId, String title, String description, String location, 
                         String incidentType, String studentId, String studentName, 
                         String status, LocalDateTime reportDate, String adminNotes) {
        super(reportId, title, description, location, status, reportDate, adminNotes);
        this.incidentType = incidentType;
        this.studentId = studentId;
        this.studentName = studentName;
    }
    
    // Constructor for creating new incident reports
    public IncidentReport(String title, String description, String location, 
                         String incidentType, String studentId, String studentName) {
        super(title, description, location);
        this.incidentType = incidentType;
        this.studentId = studentId;
        this.studentName = studentName;
    }
    
    @Override
    public String getReportType() {
        return "Incident Report";
    }
    
    @Override
    public String getPriority() {
        // Determine priority based on incident type
        switch (incidentType.toLowerCase()) {
            case "security":
                return "High";
            case "safety hazard":
                return "High";
            case "infrastructure":
                return "Medium";
            case "technology":
                return "Medium";
            case "furniture":
                return "Low";
            default:
                return "Medium";
        }
    }
    
    @Override
    public String generateSummary() {
        return String.format("Incident of type '%s' reported by %s at %s. Status: %s", 
                           incidentType, studentName, getLocation(), getStatus());
    }
    
    // Additional getters specific to IncidentReport
    public String getIncidentType() { return incidentType; }
    public String getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    
    // Override the generateFullReport to include incident-specific information
    @Override
    public String generateFullReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== ").append(getReportType()).append(" ===\n");
        report.append("Report ID: ").append(getReportId()).append("\n");
        report.append("Title: ").append(getTitle()).append("\n");
        report.append("Location: ").append(getLocation()).append("\n");
        report.append("Incident Type: ").append(incidentType).append("\n");
        report.append("Priority: ").append(getPriority()).append("\n");
        report.append("Status: ").append(getStatus()).append("\n");
        report.append("Date: ").append(getFormattedDate()).append("\n");
        report.append("Reported By: ").append(studentName).append(" (ID: ").append(studentId).append(")\n");
        report.append("Description: ").append(getDescription()).append("\n");
        report.append("Summary: ").append(generateSummary()).append("\n");
        if (!getAdminNotes().isEmpty()) {
            report.append("Admin Notes: ").append(getAdminNotes()).append("\n");
        }
        return report.toString();
    }
}
