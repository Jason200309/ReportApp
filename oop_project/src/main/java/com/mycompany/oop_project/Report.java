package com.mycompany.oop_project;

import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;

// This class now extends IncidentReport for backward compatibility
// New code should use IncidentReport, MaintenanceReport, or SecurityReport directly
public class Report extends IncidentReport {
    
    public Report(String reportId, String title, String description, String location, 
                  String incidentType, String studentId, String studentName, 
                  String status, LocalDateTime reportDate, String adminNotes) {
        super(reportId, title, description, location, incidentType, studentId, studentName, 
              status, reportDate, adminNotes);
    }
    
    // Constructor for creating new reports
    public Report(String title, String description, String location, 
                  String incidentType, String studentId, String studentName) {
        super(title, description, location, incidentType, studentId, studentName);
    }
}
