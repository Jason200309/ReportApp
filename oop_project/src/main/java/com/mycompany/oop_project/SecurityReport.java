package com.mycompany.oop_project;

import java.time.LocalDateTime;

public class SecurityReport extends AbstractReport {
    private String securityLevel;
    private String reportedBy;
    private String witnessInfo;
    private String policeInvolved;
    
    public SecurityReport(String reportId, String title, String description, String location, 
                         String securityLevel, String reportedBy, String witnessInfo,
                         String policeInvolved, String status, LocalDateTime reportDate, String adminNotes) {
        super(reportId, title, description, location, status, reportDate, adminNotes);
        this.securityLevel = securityLevel;
        this.reportedBy = reportedBy;
        this.witnessInfo = witnessInfo;
        this.policeInvolved = policeInvolved;
    }
    
    // Constructor for creating new security reports
    public SecurityReport(String title, String description, String location, 
                         String securityLevel, String reportedBy) {
        super(title, description, location);
        this.securityLevel = securityLevel;
        this.reportedBy = reportedBy;
        this.witnessInfo = "None";
        this.policeInvolved = "No";
    }
    
    @Override
    public String getReportType() {
        return "Security Report";
    }
    
    @Override
    public String getPriority() {
        // Determine priority based on security level
        switch (securityLevel.toLowerCase()) {
            case "critical":
            case "high":
                return "High";
            case "medium":
                return "Medium";
            case "low":
                return "Low";
            default:
                return "Medium";
        }
    }
    
    @Override
    public String generateSummary() {
        return String.format("Security incident of level '%s' reported by %s at %s. Police involved: %s", 
                           securityLevel, reportedBy, getLocation(), policeInvolved);
    }
    
    // Additional getters specific to SecurityReport
    public String getSecurityLevel() { return securityLevel; }
    public String getReportedBy() { return reportedBy; }
    public String getWitnessInfo() { return witnessInfo; }
    public String getPoliceInvolved() { return policeInvolved; }
    
    // Additional setters
    public void setWitnessInfo(String witnessInfo) { 
        this.witnessInfo = witnessInfo; 
    }
    public void setPoliceInvolved(String policeInvolved) { 
        this.policeInvolved = policeInvolved; 
    }
    
    // Override the generateFullReport to include security-specific information
    @Override
    public String generateFullReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== ").append(getReportType()).append(" ===\n");
        report.append("Report ID: ").append(getReportId()).append("\n");
        report.append("Title: ").append(getTitle()).append("\n");
        report.append("Location: ").append(getLocation()).append("\n");
        report.append("Security Level: ").append(securityLevel).append("\n");
        report.append("Priority: ").append(getPriority()).append("\n");
        report.append("Status: ").append(getStatus()).append("\n");
        report.append("Date: ").append(getFormattedDate()).append("\n");
        report.append("Reported By: ").append(reportedBy).append("\n");
        report.append("Witness Information: ").append(witnessInfo).append("\n");
        report.append("Police Involved: ").append(policeInvolved).append("\n");
        report.append("Description: ").append(getDescription()).append("\n");
        report.append("Summary: ").append(generateSummary()).append("\n");
        if (!getAdminNotes().isEmpty()) {
            report.append("Admin Notes: ").append(getAdminNotes()).append("\n");
        }
        return report.toString();
    }
}
