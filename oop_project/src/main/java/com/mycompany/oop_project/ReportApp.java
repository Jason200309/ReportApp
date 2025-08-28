package com.mycompany.oop_project;

import java.util.List;
import java.util.Scanner;

/**
 * ReportApp - A console-based application demonstrating the create report functionality
 * Uses abstract classes and inheritance without JavaFX dependencies
 */
public class ReportApp {
    
    private static ReportManager reportManager;
    private static Scanner scanner;
    
    public static void main(String[] args) {
        reportManager = ReportManager.getInstance();
        scanner = new Scanner(System.in);
        
        System.out.println("=== Campus Report System - Create Report Function ===");
        System.out.println("This application demonstrates abstract classes and inheritance\n");
        
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    createNewReport();
                    break;
                case 2:
                    viewAllReports();
                    break;
                case 3:
                    viewReportsByType();
                    break;
                case 4:
                    viewStatistics();
                    break;
                case 5:
                    updateReportStatus();
                    break;
                case 6:
                    deleteReport();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using the Campus Report System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Create New Report");
        System.out.println("2. View All Reports");
        System.out.println("3. View Reports by Type");
        System.out.println("4. View Statistics");
        System.out.println("5. Update Report Status");
        System.out.println("6. Delete Report");
        System.out.println("7. Exit");
        System.out.println("=================");
    }
    
    private static void createNewReport() {
        System.out.println("\n=== Create New Report ===");
        
        // Get report type
        System.out.println("Available report types:");
        String[] types = reportManager.getAvailableReportTypes();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        
        int typeChoice = getIntInput("Select report type (1-" + types.length + "): ");
        if (typeChoice < 1 || typeChoice > types.length) {
            System.out.println("Invalid choice.");
            return;
        }
        
        String reportType = types[typeChoice - 1];
        
        // Get common fields
        System.out.print("Enter report title: ");
        String title = scanner.nextLine();
        
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter location: ");
        String location = scanner.nextLine();
        
        System.out.print("Enter admin notes (optional): ");
        String adminNotes = scanner.nextLine();
        
        try {
            AbstractReport newReport = null;
            
            switch (reportType) {
                case "incident":
                    newReport = createIncidentReport(title, description, location);
                    break;
                case "maintenance":
                    newReport = createMaintenanceReport(title, description, location);
                    break;
                case "security":
                    newReport = createSecurityReport(title, description, location);
                    break;
            }
            
            if (newReport != null && !adminNotes.isEmpty()) {
                newReport.setAdminNotes(adminNotes);
            }
            
            System.out.println("\nReport created successfully!");
            System.out.println("Report ID: " + newReport.getReportId());
            System.out.println("Type: " + newReport.getReportType());
            System.out.println("Priority: " + newReport.getPriority());
            System.out.println("Status: " + newReport.getStatus());
            
        } catch (Exception e) {
            System.out.println("Error creating report: " + e.getMessage());
        }
    }
    
    private static AbstractReport createIncidentReport(String title, String description, String location) {
        System.out.println("\n--- Incident Report Details ---");
        
        System.out.println("Incident types: Infrastructure, Safety Hazard, Furniture, Technology, Security, Other");
        System.out.print("Enter incident type: ");
        String incidentType = scanner.nextLine();
        
        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine();
        
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        
        return reportManager.createIncidentReport(title, description, location, incidentType, studentId, studentName);
    }
    
    private static AbstractReport createMaintenanceReport(String title, String description, String location) {
        System.out.println("\n--- Maintenance Report Details ---");
        
        System.out.println("Maintenance types: Emergency, Critical, Preventive, Routine, Cosmetic, Upgrade");
        System.out.print("Enter maintenance type: ");
        String maintenanceType = scanner.nextLine();
        
        System.out.print("Enter equipment ID: ");
        String equipmentId = scanner.nextLine();
        
        return reportManager.createMaintenanceReport(title, description, location, maintenanceType, equipmentId);
    }
    
    private static AbstractReport createSecurityReport(String title, String description, String location) {
        System.out.println("\n--- Security Report Details ---");
        
        System.out.println("Security levels: Critical, High, Medium, Low");
        System.out.print("Enter security level: ");
        String securityLevel = scanner.nextLine();
        
        System.out.print("Enter reported by: ");
        String reportedBy = scanner.nextLine();
        
        return reportManager.createSecurityReport(title, description, location, securityLevel, reportedBy);
    }
    
    private static void viewAllReports() {
        System.out.println("\n=== All Reports ===");
        List<AbstractReport> reports = reportManager.getAllReports();
        
        if (reports.isEmpty()) {
            System.out.println("No reports found.");
            return;
        }
        
        for (AbstractReport report : reports) {
            displayReportSummary(report);
            System.out.println("---");
        }
    }
    
    private static void viewReportsByType() {
        System.out.println("\n=== View Reports by Type ===");
        System.out.println("1. Incident Reports");
        System.out.println("2. Maintenance Reports");
        System.out.println("3. Security Reports");
        
        int choice = getIntInput("Select type: ");
        String reportType = "";
        
        switch (choice) {
            case 1:
                reportType = "Incident Report";
                break;
            case 2:
                reportType = "Maintenance Report";
                break;
            case 3:
                reportType = "Security Report";
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }
        
        List<AbstractReport> reports = reportManager.getReportsByType(reportType);
        
        if (reports.isEmpty()) {
            System.out.println("No " + reportType + "s found.");
            return;
        }
        
        System.out.println("\n=== " + reportType + "s ===");
        for (AbstractReport report : reports) {
            displayReportSummary(report);
            System.out.println("---");
        }
    }
    
    private static void viewStatistics() {
        System.out.println("\n=== Report Statistics ===");
        ReportManager.ReportStatistics stats = reportManager.getStatistics();
        
        System.out.println("Report Counts:");
        System.out.println("   Total Reports: " + stats.totalReports);
        System.out.println("   Incident Reports: " + stats.incidentReports);
        System.out.println("   Maintenance Reports: " + stats.maintenanceReports);
        System.out.println("   Security Reports: " + stats.securityReports);
        
        System.out.println("\nPriority Distribution:");
        System.out.println("   High Priority: " + stats.highPriority);
        System.out.println("   Medium Priority: " + stats.mediumPriority);
        System.out.println("   Low Priority: " + stats.lowPriority);
        
        System.out.println("\nStatus Distribution:");
        System.out.println("   Under Review: " + stats.underReview);
        System.out.println("   Closed: " + stats.closed);
    }
    
    private static void updateReportStatus() {
        System.out.println("\n=== Update Report Status ===");
        
        List<AbstractReport> reports = reportManager.getAllReports();
        if (reports.isEmpty()) {
            System.out.println("No reports available to update.");
            return;
        }
        
        System.out.println("Available reports:");
        for (int i = 0; i < reports.size(); i++) {
            AbstractReport report = reports.get(i);
            System.out.println((i + 1) + ". " + report.getReportId() + " - " + report.getTitle() + " (" + report.getStatus() + ")");
        }
        
        int choice = getIntInput("Select report to update (1-" + reports.size() + "): ");
        if (choice < 1 || choice > reports.size()) {
            System.out.println("Invalid choice.");
            return;
        }
        
        AbstractReport selectedReport = reports.get(choice - 1);
        
        System.out.println("Current status: " + selectedReport.getStatus());
        System.out.println("Available statuses: Under Review, In Progress, Closed, Resolved");
        System.out.print("Enter new status: ");
        String newStatus = scanner.nextLine();
        
        System.out.print("Enter admin notes (optional): ");
        String adminNotes = scanner.nextLine();
        
        selectedReport.setStatus(newStatus);
        if (!adminNotes.isEmpty()) {
            selectedReport.setAdminNotes(adminNotes);
        }
        
        System.out.println("Report status updated successfully!");
    }
    
    private static void deleteReport() {
        System.out.println("\n=== Delete Report ===");
        
        List<AbstractReport> reports = reportManager.getAllReports();
        if (reports.isEmpty()) {
            System.out.println("No reports available to delete.");
            return;
        }
        
        System.out.println("Available reports:");
        for (int i = 0; i < reports.size(); i++) {
            AbstractReport report = reports.get(i);
            System.out.println((i + 1) + ". " + report.getReportId() + " - " + report.getTitle());
        }
        
        int choice = getIntInput("Select report to delete (1-" + reports.size() + "): ");
        if (choice < 1 || choice > reports.size()) {
            System.out.println("Invalid choice.");
            return;
        }
        
        AbstractReport selectedReport = reports.get(choice - 1);
        
        System.out.print("Are you sure you want to delete report " + selectedReport.getReportId() + "? (y/n): ");
        String confirm = scanner.nextLine();
        
        if ("y".equalsIgnoreCase(confirm) || "yes".equalsIgnoreCase(confirm)) {
            boolean deleted = reportManager.deleteReport(selectedReport.getReportId());
            if (deleted) {
                System.out.println("Report deleted successfully!");
            } else {
                System.out.println("Failed to delete report.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    private static void displayReportSummary(AbstractReport report) {
        System.out.println(report.getReportType());
        System.out.println("   ID: " + report.getReportId());
        System.out.println("   Title: " + report.getTitle());
        System.out.println("   Location: " + report.getLocation());
        System.out.println("   Priority: " + report.getPriority());
        System.out.println("   Status: " + report.getStatus());
        System.out.println("   Date: " + report.getFormattedDate());
        System.out.println("   Summary: " + report.generateSummary());
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
