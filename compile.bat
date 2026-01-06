@echo off
echo ========================================
echo  Compiling FIR Management System
echo ========================================

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile Java files
echo Compiling Java source files...
javac -d bin -cp "lib/*" src/com/police/fir/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo  Compilation Successful!
    echo ========================================
    echo.
) else (
    echo.
    echo ========================================
    echo  Compilation Failed!
    echo ========================================
    echo Please check the error messages above.
    pause
    exit /b 1
)

pause
