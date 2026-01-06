# Download MongoDB Java Driver

This project requires the MongoDB Java Driver to connect to the MongoDB database.

## Automated Download (Recommended)

### For Windows:
Run the included script:
```
download-mongodb-driver.bat
```

### For Linux/Mac:
Run the included script:
```
chmod +x download-mongodb-driver.sh
./download-mongodb-driver.sh
```

## Manual Download Instructions

1. **Download the required JAR files from Maven Central:**

   Download these 3 JAR files:
   
   - **mongodb-driver-sync-4.11.1.jar**
     - https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.11.1/mongodb-driver-sync-4.11.1.jar
   
   - **bson-4.11.1.jar**
     - https://repo1.maven.org/maven2/org/mongodb/bson/4.11.1/bson-4.11.1.jar
   
   - **mongodb-driver-core-4.11.1.jar**
     - https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.11.1/mongodb-driver-core-4.11.1.jar

2. **Copy all JAR files into this `lib` folder**

## Verification

After downloading, your `lib` folder should contain:
```
lib/
  ├── mongodb-driver-sync-4.11.1.jar
  ├── bson-4.11.1.jar
  ├── mongodb-driver-core-4.11.1.jar
  └── README.md (this file)
```

## Once Downloaded

Once you have these JAR files in the `lib` folder, you can copy the entire project folder to any other system without re-downloading. The JAR files will be included.

## Note

- The JAR files are not included by default to keep the repository size small
- After downloading once, they stay in the project folder
- When copying the project to another system, include the entire `lib` folder with the JAR files
