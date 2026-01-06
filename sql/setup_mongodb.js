// Digital Police FIR Management System - MongoDB Setup
// Run this script in MongoDB Shell (mongosh) to setup the database

// Switch to the database (creates it if doesn't exist)
use police_fir_system;

// Create the FIR collection with validation
db.createCollection("fir", {
   validator: {
      $jsonSchema: {
         bsonType: "object",
         required: ["firNumber", "complainantName", "complainantContact", "crimeType", "status"],
         properties: {
            firNumber: {
               bsonType: "string",
               description: "FIR number - required and must be unique"
            },
            complainantName: {
               bsonType: "string",
               description: "Complainant name - required"
            },
            complainantContact: {
               bsonType: "string",
               description: "Complainant contact - required"
            },
            complainantAddress: {
               bsonType: "string",
               description: "Complainant address"
            },
            accusedName: {
               bsonType: "string",
               description: "Accused person name"
            },
            accusedAddress: {
               bsonType: "string",
               description: "Accused person address"
            },
            crimeType: {
               bsonType: "string",
               description: "Type of crime - required"
            },
            crimeDescription: {
               bsonType: "string",
               description: "Crime description"
            },
            crimeLocation: {
               bsonType: "string",
               description: "Crime location"
            },
            crimeDate: {
               bsonType: "date",
               description: "Date when crime occurred"
            },
            registeredDate: {
               bsonType: "date",
               description: "FIR registration date"
            },
            investigatingOfficer: {
               bsonType: "string",
               description: "Investigating officer name"
            },
            policeStation: {
               bsonType: "string",
               description: "Police station name"
            },
            status: {
               enum: ["Registered", "Under Investigation", "Closed", "Pending"],
               description: "FIR status - required"
            },
            createdAt: {
               bsonType: "date",
               description: "Record creation timestamp"
            },
            updatedAt: {
               bsonType: "date",
               description: "Record update timestamp"
            }
         }
      }
   }
});

// Create indexes for better query performance
db.fir.createIndex({ "firNumber": 1 }, { unique: true });
db.fir.createIndex({ "complainantName": 1 });
db.fir.createIndex({ "status": 1 });
db.fir.createIndex({ "registeredDate": -1 });

// Insert sample data
db.fir.insertMany([
   {
      firNumber: "FIR/2026/001",
      complainantName: "John Doe",
      complainantContact: "9876543210",
      complainantAddress: "123 Main Street, City",
      accusedName: "Unknown",
      accusedAddress: "Unknown",
      crimeType: "Theft",
      crimeDescription: "Mobile phone theft from public place",
      crimeLocation: "Central Market",
      crimeDate: new Date("2026-01-05T14:30:00"),
      registeredDate: new Date(),
      investigatingOfficer: "Inspector Smith",
      policeStation: "Central Police Station",
      status: "Under Investigation",
      createdAt: new Date(),
      updatedAt: new Date()
   },
   {
      firNumber: "FIR/2026/002",
      complainantName: "Jane Smith",
      complainantContact: "9876543211",
      complainantAddress: "456 Park Avenue, City",
      accusedName: "Mike Johnson",
      accusedAddress: "789 Oak Street",
      crimeType: "Fraud",
      crimeDescription: "Online transaction fraud",
      crimeLocation: "Online",
      crimeDate: new Date("2026-01-04T10:00:00"),
      registeredDate: new Date(),
      investigatingOfficer: "Inspector Brown",
      policeStation: "Cyber Crime Unit",
      status: "Registered",
      createdAt: new Date(),
      updatedAt: new Date()
   }
]);

// Display success message
print("Database setup completed successfully!");
print("Database: police_fir_system");
print("Collection: fir");
print("Indexes created: firNumber (unique), complainantName, status, registeredDate");
print("Sample records inserted: 2");
