package com.police.fir;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

/**
 * Main Application Class - Digital Police FIR Management System
 */
public class FIRManagementSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static FIRDao firDao;
    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("        DIGITAL POLICE FIR MANAGEMENT SYSTEM");
        System.out.println("=".repeat(80));
        
        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            System.err.println("\nFailed to connect to database. Please check your configuration.");
            System.err.println("Exiting application...");
            return;
        }
        
        firDao = new FIRDao();
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    registerNewFIR();
                    break;
                case 2:
                    searchFIRByNumber();
                    break;
                case 3:
                    searchFIRByComplainant();
                    break;
                case 4:
                    viewAllFIRs();
                    break;
                case 5:
                    updateFIRStatus();
                    break;
                case 6:
                    updateInvestigatingOfficer();
                    break;
                case 7:
                    viewFIRsByStatus();
                    break;
                case 8:
                    deleteFIR();
                    break;
                case 0:
                    running = false;
                    System.out.println("\nThank you for using FIR Management System. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.");
            }
        }
        
        DatabaseConnection.closeConnection();
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                              MAIN MENU");
        System.out.println("=".repeat(80));
        System.out.println("1. Register New FIR");
        System.out.println("2. Search FIR by FIR Number");
        System.out.println("3. Search FIR by Complainant Name");
        System.out.println("4. View All FIRs");
        System.out.println("5. Update FIR Status");
        System.out.println("6. Update Investigating Officer");
        System.out.println("7. View FIRs by Status");
        System.out.println("8. Delete FIR");
        System.out.println("0. Exit");
        System.out.println("=".repeat(80));
    }

    private static void registerNewFIR() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                         REGISTER NEW FIR");
        System.out.println("=".repeat(80));
        
        try {
            FIR fir = new FIR();
            
            System.out.print("Enter FIR Number (e.g., FIR/2026/001): ");
            fir.setFirNumber(scanner.nextLine().trim());
            
            System.out.println("\n--- COMPLAINANT DETAILS ---");
            System.out.print("Complainant Name: ");
            fir.setComplainantName(scanner.nextLine().trim());
            
            System.out.print("Complainant Contact: ");
            fir.setComplainantContact(scanner.nextLine().trim());
            
            System.out.print("Complainant Address: ");
            fir.setComplainantAddress(scanner.nextLine().trim());
            
            System.out.println("\n--- ACCUSED DETAILS ---");
            System.out.print("Accused Name (or 'Unknown'): ");
            fir.setAccusedName(scanner.nextLine().trim());
            
            System.out.print("Accused Address (or 'Unknown'): ");
            fir.setAccusedAddress(scanner.nextLine().trim());
            
            System.out.println("\n--- CRIME DETAILS ---");
            System.out.print("Crime Type (e.g., Theft, Fraud, Assault): ");
            fir.setCrimeType(scanner.nextLine().trim());
            
            System.out.print("Crime Description: ");
            fir.setCrimeDescription(scanner.nextLine().trim());
            
            System.out.print("Crime Location: ");
            fir.setCrimeLocation(scanner.nextLine().trim());
            
            System.out.print("Crime Date & Time (yyyy-MM-dd HH:mm): ");
            String dateStr = scanner.nextLine().trim();
            fir.setCrimeDate(LocalDateTime.parse(dateStr, INPUT_FORMATTER));
            
            System.out.println("\n--- INVESTIGATION DETAILS ---");
            System.out.print("Investigating Officer: ");
            fir.setInvestigatingOfficer(scanner.nextLine().trim());
            
            System.out.print("Police Station: ");
            fir.setPoliceStation(scanner.nextLine().trim());
            
            if (firDao.registerFIR(fir)) {
                System.out.println("\n✓ FIR registered successfully!");
                System.out.println("FIR Number: " + fir.getFirNumber());
            } else {
                System.out.println("\n✗ Failed to register FIR. Please try again.");
            }
        } catch (DateTimeParseException e) {
            System.out.println("\n✗ Invalid date format! Please use yyyy-MM-dd HH:mm");
        } catch (Exception e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }

    private static void searchFIRByNumber() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                      SEARCH FIR BY NUMBER");
        System.out.println("=".repeat(80));
        
        System.out.print("Enter FIR Number: ");
        String firNumber = scanner.nextLine().trim();
        
        FIR fir = firDao.searchByFIRNumber(firNumber);
        
        if (fir != null) {
            System.out.println(fir);
        } else {
            System.out.println("\n✗ No FIR found with number: " + firNumber);
        }
    }

    private static void searchFIRByComplainant() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                  SEARCH FIR BY COMPLAINANT NAME");
        System.out.println("=".repeat(80));
        
        System.out.print("Enter Complainant Name: ");
        String name = scanner.nextLine().trim();
        
        List<FIR> firs = firDao.searchByComplainantName(name);
        
        if (firs.isEmpty()) {
            System.out.println("\n✗ No FIRs found for complainant: " + name);
        } else {
            System.out.println("\nFound " + firs.size() + " FIR(s):");
            for (FIR fir : firs) {
                System.out.println(fir);
            }
        }
    }

    private static void viewAllFIRs() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                          ALL REGISTERED FIRs");
        System.out.println("=".repeat(80));
        
        List<FIR> firs = firDao.getAllFIRs();
        
        if (firs.isEmpty()) {
            System.out.println("\nNo FIRs registered in the system.");
        } else {
            System.out.println("\nTotal FIRs: " + firs.size());
            for (FIR fir : firs) {
                System.out.println(fir);
            }
        }
    }

    private static void updateFIRStatus() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                         UPDATE FIR STATUS");
        System.out.println("=".repeat(80));
        
        System.out.print("Enter FIR Number: ");
        String firNumber = scanner.nextLine().trim();
        
        System.out.println("\nAvailable Statuses:");
        System.out.println("1. Registered");
        System.out.println("2. Under Investigation");
        System.out.println("3. Closed");
        System.out.println("4. Pending");
        
        int choice = getIntInput("Select new status (1-4): ");
        String status = "";
        
        switch (choice) {
            case 1: status = "Registered"; break;
            case 2: status = "Under Investigation"; break;
            case 3: status = "Closed"; break;
            case 4: status = "Pending"; break;
            default:
                System.out.println("\n✗ Invalid choice!");
                return;
        }
        
        if (firDao.updateStatus(firNumber, status)) {
            System.out.println("\n✓ FIR status updated successfully to: " + status);
        } else {
            System.out.println("\n✗ Failed to update FIR status.");
        }
    }

    private static void updateInvestigatingOfficer() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                   UPDATE INVESTIGATING OFFICER");
        System.out.println("=".repeat(80));
        
        System.out.print("Enter FIR Number: ");
        String firNumber = scanner.nextLine().trim();
        
        System.out.print("Enter Investigating Officer Name: ");
        String officerName = scanner.nextLine().trim();
        
        if (firDao.updateInvestigatingOfficer(firNumber, officerName)) {
            System.out.println("\n✓ Investigating officer updated successfully!");
        } else {
            System.out.println("\n✗ Failed to update investigating officer.");
        }
    }

    private static void viewFIRsByStatus() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                        VIEW FIRs BY STATUS");
        System.out.println("=".repeat(80));
        
        System.out.println("\n1. Registered");
        System.out.println("2. Under Investigation");
        System.out.println("3. Closed");
        System.out.println("4. Pending");
        
        int choice = getIntInput("Select status (1-4): ");
        String status = "";
        
        switch (choice) {
            case 1: status = "Registered"; break;
            case 2: status = "Under Investigation"; break;
            case 3: status = "Closed"; break;
            case 4: status = "Pending"; break;
            default:
                System.out.println("\n✗ Invalid choice!");
                return;
        }
        
        List<FIR> firs = firDao.getFIRsByStatus(status);
        
        if (firs.isEmpty()) {
            System.out.println("\n✗ No FIRs found with status: " + status);
        } else {
            System.out.println("\nFound " + firs.size() + " FIR(s) with status '" + status + "':");
            for (FIR fir : firs) {
                System.out.println(fir);
            }
        }
    }

    private static void deleteFIR() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                            DELETE FIR");
        System.out.println("=".repeat(80));
        
        System.out.print("Enter FIR Number to delete: ");
        String firNumber = scanner.nextLine().trim();
        
        System.out.print("Are you sure you want to delete this FIR? (yes/no): ");
        String confirmation = scanner.nextLine().trim().toLowerCase();
        
        if (confirmation.equals("yes") || confirmation.equals("y")) {
            if (firDao.deleteFIR(firNumber)) {
                System.out.println("\n✓ FIR deleted successfully!");
            } else {
                System.out.println("\n✗ Failed to delete FIR. Please check the FIR number.");
            }
        } else {
            System.out.println("\n✗ Deletion cancelled.");
        }
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
