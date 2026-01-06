# Digital Police FIR Management System

A console-based Java application for managing Police FIR (First Information Report) records using MongoDB database.

## Features

- **Register New FIR**: Create and store FIR records with complete details
- **Search FIR**: Search by FIR number or complainant name
- **View All FIRs**: Display all registered FIRs
- **Update Status**: Change FIR status (Registered, Under Investigation, Closed, Pending)
- **Update Investigating Officer**: Assign or change investigating officers
- **Filter by Status**: View FIRs filtered by their current status
- **Delete FIR**: Remove FIR records from the system

## Project Structure

```
fir management/
│
├── src/
│   └── com/
│       └── police/
│           └── fir/
│               ├── FIR.java                    # FIR Model Class
│               ├── DatabaseConnection.java      # Database Connection Manager
│               ├── FIRDao.java                  # Data Access Object
│               └── FIRManagementSystem.java    # Main Application
│
├── lib/
│   ├── README.md                               # MySQL Connector download instructions
│   └── mysql-connector-j-x.x.xx.jar           # MySQL JDBC Driver (to be downloaded)
│
├── sql/
│   └── setup_database.sql                      # Database setup script
│
├── bin/                                        # Compiled classes (auto-generated)
│
├── config.properties                           # Database configuration
├── compile.bat                                 # Windows compile script
├── compile.sh                                  # Linux/Mac compile script
├── run.bat                                     # Windows run script
├── run.sh                                      # Linux/Mac run script
└── README.md                                   # This file
```

## Prerequisites

1. **Java Development Kit (JDK)**
   - JDK 8 or higher
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version` and `javac -version`

2. **MongoDB Database**
   - MongoDB 4.0 or higher
   - Download from: https://www.mongodb.com/try/download/community
   - Or install via package manager (Windows: `choco install mongodb`, Mac: `brew install mongodb-community`)
   - Ensure MongoDB service is running

3. **MongoDB Java Driver**
   - See instructions in `lib/README.md`
   - Or run the included download script: `download-mongodb-driver.bat` (Windows) or `./download-mongodb-driver.sh` (Linux/Mac)

## Setup Instructions

### Step 1: Download MongoDB Java Driver

**Option A: Automated (Recommended)**

**For Windows:**
```bash
download-mongodb-driver.bat
```

**For Linux/Mac:**
```bash
chmod +x download-mongodb-driver.sh
./download-mongodb-driver.sh
```

**Option B: Manual Download**

1. Download the following JAR files:
   - [mongodb-driver-sync-4.11.1.jar](https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.11.1/mongodb-driver-sync-4.11.1.jar)
   - [bson-4.11.1.jar](https://repo1.maven.org/maven2/org/mongodb/bson/4.11.1/bson-4.11.1.jar)
   - [mongodb-driver-core-4.11.1.jar](https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.11.1/mongodb-driver-core-4.11.1.jar)
2. Place all three JAR files in the `lib` folder

### Step 2: Setup MongoDB Database

**Option A: Using MongoDB Shell (mongosh)**
```bash
mongosh < sql/setup_mongodb.js
```

**Option B: Using MongoDB Compass (GUI)**
1. Open MongoDB Compass
2. Connect to `mongodb://localhost:27017`
3. Create database: `police_fir_system`
4. Create collection: `fir`

**Option C: MongoDB will auto-create on first run**
- The database and collection will be created automatically when you register the first FIR

### Step 3: Configure Database Connection

1. Open `config.properties` file
2. Update if needed (default is local MongoDB):
   ```properties
   db.connectionString=mongodb://localhost:27017
   db.name=police_fir_system
   ```

For MongoDB Atlas (cloud):
```properties
db.connectionString=mongodb+srv://username:password@cluster.mongodb.net/
db.name=police_fir_system
```

### Step 4: Compile the Project

**For Windows:**
```bash
compile.bat
```

**For Linux/Mac:**
```bash
chmod +x compile.sh
./compile.sh
```

### Step 5: Run the Application

**For Windows:**
```bash
run.bat
```

**For Linux/Mac:**
```bash
chmod +x run.sh
./run.sh
```

## Running on Any System

This project is designed to be **completely portable**. To move it to another system:

1. **Copy the entire project folder** to the new system (including the `lib` folder with JAR files)
2. **Ensure prerequisites are installed**:
   - Java JDK
   - MongoDB Database (running)
3. **No need to re-download JARs** - they're already in the `lib` folder!
4. **Update `config.properties`** if MongoDB is on a different host/port
5. **Optionally import sample data**:
   - Run `mongosh < sql/setup_mongodb.js`
6. **Compile and run** using the provided scripts

**All dependencies included!** Once you download the MongoDB driver JARs once, they stay in the project folder and can be copied to any other system.

## Usage Guide

### Main Menu Options

1. **Register New FIR**
   - Enter all required details (FIR number, complainant info, crime details, etc.)
   - Date format: `yyyy-MM-dd HH:mm` (e.g., `2026-01-06 14:30`)

2. **Search FIR by FIR Number**
   - Enter the exact FIR number to retrieve details

3. **Search FIR by Complainant Name**
   - Enter partial or full name to find all matching FIRs

4. **View All FIRs**
   - Displays all registered FIRs in the system

5. **Update FIR Status**
   - Change status between: Registered, Under Investigation, Closed, Pending

6. **Update Investigating Officer**
   - Assign or change the investigating officer for a FIR

7. **View FIRs by Status**
   - Filter and view FIRs based on their current status

8. **Delete FIR**
   - Permanently remove a FIR from the system (requires confirmation)

### Sample FIR Number Format
```
FIR/2026/001
FIR/2026/002
...
```

### Sample Date/Time Input
```
2026-01-06 14:30
2026-01-05 09:15
```

## Database Schema

The application uses MongoDB with a single collection `fir` with the following structure:

- `firNumber` - Unique FIR identifier (String, indexed, unique)
- `complainantName` - Name of the complainant (String, indexed)
- `complainantContact` - Contact number (String)
- `complainantAddress` - Address of complainant (String)
- `accusedName` - Name of accused person (String)
- `accusedAddress` - Address of accused (String)
- `crimeType` - Type of crime (String)
- `crimeDescription` - Detailed description (String)
- `crimeLocation` - Location where crime occurred (String)
- `crimeDate` - Date and time of crime (Date)
- `registeredDate` - FIR registration timestamp (Date)
- `investigatingOfficer` - Assigned officer name (String)
- `policeStation` - Police station name (String)
- `status` - Current status: "Registered", "Under Investigation", "Closed", or "Pending" (String, indexed)
- `createdAt` - Record creation timestamp (Date)
- `updatedAt` - Last update timestamp (Date)

**Indexes:**
- `firNumber` (unique)
- `complainantName`
- `status`
- `registeredDate` (descending)

## Troubleshooting

### Common Issues

1. **"MongoDB Java Driver classes not found"**
   - Ensure all 3 JAR files are in the `lib` folder:
     - mongodb-driver-sync-4.11.1.jar
     - bson-4.11.1.jar
     - mongodb-driver-core-4.11.1.jar
   - Run the download script: `download-mongodb-driver.bat` or `./download-mongodb-driver.sh`

2. **"Database connection failed"**
   - Verify MongoDB service is running:
     - Windows: Check Services or run `mongod --version`
     - Linux/Mac: `sudo systemctl status mongod` or `brew services list`
   - Check connection string in `config.properties`
   - Default connection: `mongodb://localhost:27017`

3. **"Compilation Failed"**
   - Verify JDK is properly installed
   - Check JAVA_HOME environment variable is set
   - Ensure all `.java` files are in correct directories
   - Verify all MongoDB driver JARs are in `lib` folder

4. **"Class not found" error**
   - Run `compile.bat` or `compile.sh` before running the application
   - Check that `bin` directory contains compiled `.class` files
   - Verify classpath includes `lib/*`

5. **"MongoTimeoutException" or "Connection timeout"**
   - Check if MongoDB is running: `mongosh` (should connect)
   - Verify firewall settings allow MongoDB connection
   - For MongoDB Atlas, check network access whitelist

## MongoDB Connection Options

### Local MongoDB (Default)
```properties
db.connectionString=mongodb://localhost:27017
db.name=police_fir_system
```

### MongoDB with Authentication
```properties
db.connectionString=mongodb://username:password@localhost:27017
db.name=police_fir_system
```

### MongoDB Atlas (Cloud)
```properties
db.connectionString=mongodb+srv://username:password@cluster0.xxxxx.mongodb.net/?retryWrites=true&w=majority
db.name=police_fir_system
```

## Technologies Used

- **Java**: Console-based application
- **MongoDB**: NoSQL database management system
- **MongoDB Java Driver**: Database connectivity
- **BSON**: Binary JSON for MongoDB documents

## Version

- Version: 1.0
- Date: January 2026

## License

This is an educational project for learning Java and database management.

## Support

For issues or questions:
1. Check the Troubleshooting section
2. Verify all setup steps are completed
3. Ensure all prerequisites are properly installed

---

**Important**: After downloading the MongoDB driver JARs once, you can copy the entire project folder (including the `lib` folder) to any other computer. The JAR files will be included and won't need to be re-downloaded!
#   C o n s l e - b a s e d - F I R - M a n a g e m e n t - i n - j a v a  
 