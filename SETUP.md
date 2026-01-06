# Quick Setup Guide - FIR Management System (MongoDB)

## Step-by-Step Setup

### 1. Download MongoDB Driver JARs (ONE TIME ONLY)

Run the automated download script:

**Windows:**
```
download-mongodb-driver.bat
```

**Linux/Mac:**
```
chmod +x download-mongodb-driver.sh
./download-mongodb-driver.sh
```

This will download 3 JAR files into the `lib` folder:
- mongodb-driver-sync-4.11.1.jar
- bson-4.11.1.jar
- mongodb-driver-core-4.11.1.jar

**After this step, you can copy the entire project folder to any other system - no need to re-download!**

---

### 2. Install and Start MongoDB

**Windows:**
- Download from: https://www.mongodb.com/try/download/community
- Or use Chocolatey: `choco install mongodb`
- Start MongoDB: It should auto-start as a service

**Mac:**
```
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

**Linux (Ubuntu/Debian):**
```
sudo apt-get install -y mongodb
sudo systemctl start mongodb
sudo systemctl enable mongodb
```

Verify MongoDB is running:
```
mongosh
```
(You should see MongoDB shell connect successfully. Type `exit` to quit.)

---

### 3. Setup Database (Optional - auto-creates on first use)

**Option A: Load sample data**
```
mongosh < sql/setup_mongodb.js
```

**Option B: Let it auto-create**
- The database will be created automatically when you register your first FIR
- Skip this step if you don't want sample data

---

### 4. Configure Connection (Usually no changes needed)

Edit `config.properties` only if MongoDB is NOT running locally:

```properties
# Default (local MongoDB) - works for most cases
db.connectionString=mongodb://localhost:27017
db.name=police_fir_system
```

---

### 5. Compile the Project

**Windows:**
```
compile.bat
```

**Linux/Mac:**
```
chmod +x compile.sh
./compile.sh
```

---

### 6. Run the Application

**Windows:**
```
run.bat
```

**Linux/Mac:**
```
chmod +x run.sh
./run.sh
```

---

## Moving to Another Computer

1. **Copy the ENTIRE project folder** to the new computer
   - Make sure to include the `lib` folder with all JAR files!
   
2. **Install MongoDB** on the new computer (see Step 2)

3. **Optional**: Import database from the old computer
   ```
   # On old computer: Export data
   mongoexport --db=police_fir_system --collection=fir --out=fir_backup.json
   
   # On new computer: Import data
   mongoimport --db=police_fir_system --collection=fir --file=fir_backup.json
   ```

4. **Compile and run** (see Steps 5 & 6)

**No need to re-download JARs!** They're already in your project folder.

---

## Troubleshooting

**Problem**: "MongoDB connection failed"
- **Solution**: Check if MongoDB is running: `mongosh`
- If not running: 
  - Windows: Start "MongoDB Server" service
  - Mac: `brew services start mongodb-community`
  - Linux: `sudo systemctl start mongodb`

**Problem**: "Class not found" or "JAR not found"
- **Solution**: Make sure all 3 JAR files are in `lib` folder
- Re-run the download script if needed

**Problem**: "Compilation error"
- **Solution**: Ensure JDK is installed: `javac -version`
- Install JDK if needed from: https://www.oracle.com/java/technologies/downloads/

---

## Quick Reference

| Task | Windows | Linux/Mac |
|------|---------|-----------|
| Download JARs | `download-mongodb-driver.bat` | `./download-mongodb-driver.sh` |
| Setup Database | `mongosh < sql/setup_mongodb.js` | `mongosh < sql/setup_mongodb.js` |
| Compile | `compile.bat` | `./compile.sh` |
| Run | `run.bat` | `./run.sh` |
| Check MongoDB | `mongosh` | `mongosh` |

---

**That's it!** You're ready to use the FIR Management System.
