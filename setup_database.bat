@echo off
echo ========================================
echo  Setting up MongoDB Database
echo ========================================
echo.

echo This will create the database and insert sample FIR records.
echo.
echo Please run the following commands in MongoDB Compass or MongoDB Shell:
echo.
echo 1. Connect to: mongodb://localhost:27017
echo 2. Create database: police_fir_system
echo 3. Create collection: fir
echo.
echo OR simply run the application - it will auto-create the database!
echo.
echo ========================================
echo  Quick Setup - Copy and paste in mongosh:
echo ========================================
echo.
type sql\setup_mongodb.js
echo.
echo ========================================
pause
