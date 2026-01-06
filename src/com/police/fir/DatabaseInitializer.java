package com.police.fir;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;

/**
 * Database Initializer - Sets up MongoDB with sample data
 */
public class DatabaseInitializer {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  MongoDB Database Initializer");
        System.out.println("========================================\n");
        
        try {
            // Get database connection
            MongoDatabase database = DatabaseConnection.getDatabase();
            
            if (database == null) {
                System.err.println("Failed to connect to MongoDB!");
                System.err.println("Please ensure MongoDB is running on localhost:27017");
                return;
            }
            
            // Create collection
            MongoCollection<Document> firCollection = database.getCollection("fir");
            System.out.println("✓ Collection 'fir' ready");
            
            // Create indexes
            firCollection.createIndex(new Document("firNumber", 1));
            System.out.println("✓ Created index on firNumber");
            
            firCollection.createIndex(new Document("complainantName", 1));
            System.out.println("✓ Created index on complainantName");
            
            firCollection.createIndex(new Document("status", 1));
            System.out.println("✓ Created index on status");
            
            firCollection.createIndex(new Document("registeredDate", -1));
            System.out.println("✓ Created index on registeredDate\n");
            
            // Check if sample data already exists
            long count = firCollection.countDocuments();
            if (count > 0) {
                System.out.println("Database already has " + count + " FIR records.");
                System.out.print("Do you want to add sample data anyway? (yes/no): ");
                
                java.util.Scanner scanner = new java.util.Scanner(System.in);
                String response = scanner.nextLine().trim().toLowerCase();
                
                if (!response.equals("yes") && !response.equals("y")) {
                    System.out.println("\nSetup completed - no sample data added.");
                    DatabaseConnection.closeConnection();
                    return;
                }
            }
            
            // Insert sample FIR records
            System.out.println("\nInserting sample FIR records...");
            
            Document fir1 = new Document("firNumber", "FIR/2026/001")
                    .append("complainantName", "John Doe")
                    .append("complainantContact", "9876543210")
                    .append("complainantAddress", "123 Main Street, City")
                    .append("accusedName", "Unknown")
                    .append("accusedAddress", "Unknown")
                    .append("crimeType", "Theft")
                    .append("crimeDescription", "Mobile phone theft from public place")
                    .append("crimeLocation", "Central Market")
                    .append("crimeDate", toDate(LocalDateTime.of(2026, 1, 5, 14, 30)))
                    .append("registeredDate", new Date())
                    .append("investigatingOfficer", "Inspector Smith")
                    .append("policeStation", "Central Police Station")
                    .append("status", "Under Investigation")
                    .append("createdAt", new Date())
                    .append("updatedAt", new Date());
            
            Document fir2 = new Document("firNumber", "FIR/2026/002")
                    .append("complainantName", "Jane Smith")
                    .append("complainantContact", "9876543211")
                    .append("complainantAddress", "456 Park Avenue, City")
                    .append("accusedName", "Mike Johnson")
                    .append("accusedAddress", "789 Oak Street")
                    .append("crimeType", "Fraud")
                    .append("crimeDescription", "Online transaction fraud")
                    .append("crimeLocation", "Online")
                    .append("crimeDate", toDate(LocalDateTime.of(2026, 1, 4, 10, 0)))
                    .append("registeredDate", new Date())
                    .append("investigatingOfficer", "Inspector Brown")
                    .append("policeStation", "Cyber Crime Unit")
                    .append("status", "Registered")
                    .append("createdAt", new Date())
                    .append("updatedAt", new Date());
            
            Document fir3 = new Document("firNumber", "FIR/2026/003")
                    .append("complainantName", "Robert Williams")
                    .append("complainantContact", "9876543212")
                    .append("complainantAddress", "789 Oak Lane, City")
                    .append("accusedName", "Sarah Connor")
                    .append("accusedAddress", "321 Pine Street")
                    .append("crimeType", "Assault")
                    .append("crimeDescription", "Physical assault in a public area")
                    .append("crimeLocation", "City Park")
                    .append("crimeDate", toDate(LocalDateTime.of(2026, 1, 3, 18, 45)))
                    .append("registeredDate", new Date())
                    .append("investigatingOfficer", "Inspector Davis")
                    .append("policeStation", "South Police Station")
                    .append("status", "Under Investigation")
                    .append("createdAt", new Date())
                    .append("updatedAt", new Date());
            
            firCollection.insertMany(Arrays.asList(fir1, fir2, fir3));
            
            System.out.println("✓ Inserted 3 sample FIR records");
            System.out.println("\nSample FIR Numbers:");
            System.out.println("  - FIR/2026/001 (Theft - Under Investigation)");
            System.out.println("  - FIR/2026/002 (Fraud - Registered)");
            System.out.println("  - FIR/2026/003 (Assault - Under Investigation)");
            
            System.out.println("\n========================================");
            System.out.println("  Database Setup Complete!");
            System.out.println("========================================");
            System.out.println("\nDatabase: police_fir_system");
            System.out.println("Collection: fir");
            System.out.println("Total records: " + firCollection.countDocuments());
            System.out.println("\nYou can now run the FIR Management System!");
            
            DatabaseConnection.closeConnection();
            
        } catch (Exception e) {
            System.err.println("\nError setting up database:");
            e.printStackTrace();
        }
    }
    
    private static Date toDate(LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
}
