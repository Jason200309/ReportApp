package com.mycompany.oop_project;

import java.time.LocalDateTime;

/**
 * Factory class for creating different types of reports
 * Demonstrates the Factory Pattern
 */
public class ReportFactory {
    
    public static final String INCIDENT_REPORT = "incident";
    public static final String MAINTENANCE_REPORT = "maintenance";
    public static final String SECURITY_REPORT = "security";
    
    /**
     * Creates a report based on the specified type
     * @param reportType The type of report to create
     * @param title Report title
     * @param description Report description
     * @param location Report location
     * @param additionalParams Additional parameters specific to the report type
     * @return AbstractReport instance
     */
    public static AbstractReport createReport(String reportType, String title, 
                                            String description, String location, 
                                            Object... additionalParams) {
        
        switch (reportType.toLowerCase()) {
            case INCIDENT_REPORT:
                if (additionalParams.length >= 2) {
                    String incidentType = (String) additionalParams[0];
                    String studentId = (String) additionalParams[1];
                    String studentName = additionalParams.length >= 3 ? (String) additionalParams[2] : "Unknown";
                    return new IncidentReport(title, description, location, incidentType, studentId, studentName);
                }
                break;
                
            case MAINTENANCE_REPORT:
                if (additionalParams.length >= 2) {
                    String maintenanceType = (String) additionalParams[0];
                    String equipmentId = (String) additionalParams[1];
                    return new MaintenanceReport(title, description, location, maintenanceType, equipmentId);
                }
                break;
                
            case SECURITY_REPORT:
                if (additionalParams.length >= 2) {
                    String securityLevel = (String) additionalParams[0];
                    String reportedBy = (String) additionalParams[1];
                    return new SecurityReport(title, description, location, securityLevel, reportedBy);
                }
                break;
                
            default:
                throw new IllegalArgumentException("Unknown report type: " + reportType);
        }
        
        throw new IllegalArgumentException("Insufficient parameters for report type: " + reportType);
    }
    
    /**
     * Creates a report from database data
     * @param reportType The type of report
     * @param reportId Report ID
     * @param title Report title
     * @param description Report description
     * @param location Report location
     * @param status Report status
     * @param reportDate Report date
     * @param adminNotes Admin notes
     * @param additionalParams Additional parameters specific to the report type
     * @return AbstractReport instance
     */
    public static AbstractReport createReportFromDB(String reportType, String reportId, 
                                                   String title, String description, String location,
                                                   String status, LocalDateTime reportDate, 
                                                   String adminNotes, Object... additionalParams) {
        
        switch (reportType.toLowerCase()) {
            case INCIDENT_REPORT:
                if (additionalParams.length >= 3) {
                    String incidentType = (String) additionalParams[0];
                    String studentId = (String) additionalParams[1];
                    String studentName = (String) additionalParams[2];
                    return new IncidentReport(reportId, title, description, location, 
                                            incidentType, studentId, studentName, 
                                            status, reportDate, adminNotes);
                }
                break;
                
            case MAINTENANCE_REPORT:
                if (additionalParams.length >= 4) {
                    String maintenanceType = (String) additionalParams[0];
                    String assignedTechnician = (String) additionalParams[1];
                    String estimatedCost = (String) additionalParams[2];
                    String equipmentId = (String) additionalParams[3];
                    return new MaintenanceReport(reportId, title, description, location,
                                               maintenanceType, assignedTechnician, estimatedCost,
                                               equipmentId, status, reportDate, adminNotes);
                }
                break;
                
            case SECURITY_REPORT:
                if (additionalParams.length >= 4) {
                    String securityLevel = (String) additionalParams[0];
                    String reportedBy = (String) additionalParams[1];
                    String witnessInfo = (String) additionalParams[2];
                    String policeInvolved = (String) additionalParams[3];
                    return new SecurityReport(reportId, title, description, location,
                                            securityLevel, reportedBy, witnessInfo,
                                            policeInvolved, status, reportDate, adminNotes);
                }
                break;
                
            default:
                throw new IllegalArgumentException("Unknown report type: " + reportType);
        }
        
        throw new IllegalArgumentException("Insufficient parameters for report type: " + reportType);
    }
    
    /**
     * Gets the available report types
     * @return Array of available report types
     */
    public static String[] getAvailableReportTypes() {
        return new String[]{INCIDENT_REPORT, MAINTENANCE_REPORT, SECURITY_REPORT};
    }
}
