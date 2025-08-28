package com.mycompany.oop_project;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class AbstractReport {
    protected String reportId;
    protected String title;
    protected String description;
    protected String location;
    protected String status;
    protected LocalDateTime reportDate;
    protected String adminNotes;
    
    public AbstractReport(String reportId, String title, String description, String location, 
                         String status, LocalDateTime reportDate, String adminNotes) {
        this.reportId = reportId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.status = status;
        this.reportDate = reportDate;
        this.adminNotes = adminNotes;
    }
    
    public AbstractReport(String title, String description, String location) {
        this.reportId = generateReportId();
        this.title = title;
        this.description = description;
        this.location = location;
        this.status = "Under Review";
        this.reportDate = LocalDateTime.now();
        this.adminNotes = "";
    }
    
    // Abstract methods that must be implemented by subclasses
    public abstract String getReportType();
    public abstract String getPriority();
    public abstract String generateSummary();
    
    // Template method pattern - defines the algorithm structure
    public abstract String generateFullReport(); 
    
    // Common methods shared by all report types
    protected String generateReportId() {
        return "RPT" + System.currentTimeMillis();
    }
    
    public String getFormattedDate() {
        if (reportDate != null) {
            return reportDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        }
        return "";
    }
    
    // Getters
    public String getReportId() { return reportId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public LocalDateTime getReportDate() { return reportDate; }
    public String getAdminNotes() { return adminNotes; }
    
    // Setters
    public void setStatus(String status) { this.status = status; }
    public void setAdminNotes(String adminNotes) { this.adminNotes = adminNotes; }
    
    // Hook method - can be overridden by subclasses
    protected String getDefaultStatus() {
        return "Under Review";
    }
}
