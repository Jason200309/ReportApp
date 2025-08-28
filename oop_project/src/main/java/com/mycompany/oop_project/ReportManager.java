package com.mycompany.oop_project;

//import java.time.LocalDateTime;//
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ReportManager class for managing reports in memory
 * Provides CRUD operations without database dependency
 */
public class ReportManager {
    private static ReportManager instance;
    private List<AbstractReport> reports;
    
    private ReportManager() {
        reports = new ArrayList<>();
        // Add some sample data
        initializeSampleData();
    }
    
    public static ReportManager getInstance() {
        if (instance == null) {
            instance = new ReportManager();
        }
        return instance;
    }
    
    /**
     * Initialize sample data for demonstration
     */
    private void initializeSampleData() {
        // Add sample incident reports
        AbstractReport incident1 = ReportFactory.createReport(
            ReportFactory.INCIDENT_REPORT,
            "Broken Window in Library",
            "A window in the main library is broken and needs repair",
            "Main Library, 1st Floor",
            "Infrastructure", "student001", "Alice Johnson"
        );
        reports.add(incident1);
        
        AbstractReport incident2 = ReportFactory.createReport(
            ReportFactory.INCIDENT_REPORT,
            "Faulty Projector in Room 201",
            "The projector in Room 201 is not working properly",
            "Building B, Room 201",
            "Technology", "student002", "Bob Smith"
        );
        reports.add(incident2);
        
        // Add sample maintenance reports
        AbstractReport maintenance1 = ReportFactory.createReport(
            ReportFactory.MAINTENANCE_REPORT,
            "HVAC System Repair",
            "Air conditioning system needs maintenance",
            "Building A, Basement",
            "Routine", "HVAC-001"
        );
        reports.add(maintenance1);
        
        // Add sample security reports
        AbstractReport security1 = ReportFactory.createReport(
            ReportFactory.SECURITY_REPORT,
            "Unauthorized Access Attempt",
            "Someone tried to access restricted area",
            "Computer Lab, Building C",
            "High", "Security Guard"
        );
        reports.add(security1);
    }
    
    /**
     * Create a new report
     */
    public AbstractReport createReport(String reportType, String title, String description, 
                                     String location, Object... additionalParams) {
        AbstractReport newReport = ReportFactory.createReport(reportType, title, description, location, additionalParams);
        reports.add(newReport);
        return newReport;
    }
    
    /**
     * Create a new incident report
     */
    public IncidentReport createIncidentReport(String title, String description, String location,
                                             String incidentType, String studentId, String studentName) {
        IncidentReport report = new IncidentReport(title, description, location, incidentType, studentId, studentName);
        reports.add(report);
        return report;
    }
    
    /**
     * Create a new maintenance report
     */
    public MaintenanceReport createMaintenanceReport(String title, String description, String location,
                                                   String maintenanceType, String equipmentId) {
        MaintenanceReport report = new MaintenanceReport(title, description, location, maintenanceType, equipmentId);
        reports.add(report);
        return report;
    }
    
    /**
     * Create a new security report
     */
    public SecurityReport createSecurityReport(String title, String description, String location,
                                             String securityLevel, String reportedBy) {
        SecurityReport report = new SecurityReport(title, description, location, securityLevel, reportedBy);
        reports.add(report);
        return report;
    }
    
    /**
     * Get all reports
     */
    public List<AbstractReport> getAllReports() {
        return new ArrayList<>(reports);
    }
    
    /**
     * Get reports by type
     */
    public List<AbstractReport> getReportsByType(String reportType) {
        return reports.stream()
                     .filter(report -> report.getReportType().equalsIgnoreCase(reportType))
                     .collect(Collectors.toList());
    }
    
    /**
     * Get reports by student ID
     */
    public List<AbstractReport> getReportsByStudent(String studentId) {
        return reports.stream()
                     .filter(report -> report instanceof IncidentReport)
                     .map(report -> (IncidentReport) report)
                     .filter(report -> report.getStudentId().equals(studentId))
                     .collect(Collectors.toList());
    }
    
    /**
     * Get reports by status
     */
    public List<AbstractReport> getReportsByStatus(String status) {
        return reports.stream()
                     .filter(report -> report.getStatus().equalsIgnoreCase(status))
                     .collect(Collectors.toList());
    }
    
    /**
     * Get reports by priority
     */
    public List<AbstractReport> getReportsByPriority(String priority) {
        return reports.stream()
                     .filter(report -> report.getPriority().equalsIgnoreCase(priority))
                     .collect(Collectors.toList());
    }
    
    /**
     * Update report status
     */
    public boolean updateReportStatus(String reportId, String newStatus) {
        for (AbstractReport report : reports) {
            if (report.getReportId().equals(reportId)) {
                report.setStatus(newStatus);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Update report admin notes
     */
    public boolean updateReportNotes(String reportId, String adminNotes) {
        for (AbstractReport report : reports) {
            if (report.getReportId().equals(reportId)) {
                report.setAdminNotes(adminNotes);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Delete a report
     */
    public boolean deleteReport(String reportId) {
        return reports.removeIf(report -> report.getReportId().equals(reportId));
    }
    
    /**
     * Get report by ID
     */
    public AbstractReport getReportById(String reportId) {
        return reports.stream()
                     .filter(report -> report.getReportId().equals(reportId))
                     .findFirst()
                     .orElse(null);
    }
    
    /**
     * Get statistics
     */
    public ReportStatistics getStatistics() {
        long totalReports = reports.size();
        long incidentReports = reports.stream().filter(r -> r instanceof IncidentReport).count();
        long maintenanceReports = reports.stream().filter(r -> r instanceof MaintenanceReport).count();
        long securityReports = reports.stream().filter(r -> r instanceof SecurityReport).count();
        
        long highPriority = reports.stream().filter(r -> r.getPriority().equals("High")).count();
        long mediumPriority = reports.stream().filter(r -> r.getPriority().equals("Medium")).count();
        long lowPriority = reports.stream().filter(r -> r.getPriority().equals("Low")).count();
        
        long underReview = reports.stream().filter(r -> r.getStatus().equals("Under Review")).count();
        long closed = reports.stream().filter(r -> r.getStatus().equals("Closed")).count();
        
        return new ReportStatistics(totalReports, incidentReports, maintenanceReports, securityReports,
                                  highPriority, mediumPriority, lowPriority, underReview, closed);
    }
    
    /**
     * Clear all reports (for testing)
     */
    public void clearAllReports() {
        reports.clear();
    }
    
    /**
     * Get available report types
     */
    public String[] getAvailableReportTypes() {
        return ReportFactory.getAvailableReportTypes();
    }
    
    /**
     * Inner class for report statistics
     */
    public static class ReportStatistics {
        public final long totalReports;
        public final long incidentReports;
        public final long maintenanceReports;
        public final long securityReports;
        public final long highPriority;
        public final long mediumPriority;
        public final long lowPriority;
        public final long underReview;
        public final long closed;
        
        public ReportStatistics(long totalReports, long incidentReports, long maintenanceReports, 
                              long securityReports, long highPriority, long mediumPriority, 
                              long lowPriority, long underReview, long closed) {
            this.totalReports = totalReports;
            this.incidentReports = incidentReports;
            this.maintenanceReports = maintenanceReports;
            this.securityReports = securityReports;
            this.highPriority = highPriority;
            this.mediumPriority = mediumPriority;
            this.lowPriority = lowPriority;
            this.underReview = underReview;
            this.closed = closed;
        }
    }
}
