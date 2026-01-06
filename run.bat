@echo off
echo ========================================
echo  Digital Police FIR Management System
echo ========================================
echo.

REM Check if compiled classes exist
if not exist "bin\com\police\fir\FIRManagementSystem.class" (
    echo Error: Compiled classes not found!
    echo Please run compile.bat first.
    echo.
    pause
    exit /b 1
)

REM Run the application
java -cp "bin;lib/*" com.police.fir.FIRManagementSystem

pause
