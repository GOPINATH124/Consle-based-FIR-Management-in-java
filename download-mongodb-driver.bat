@echo off
echo ========================================
echo  MongoDB Java Driver Downloader
echo ========================================
echo.

REM Check if lib directory exists
if not exist "lib" mkdir lib

echo Downloading MongoDB Java Driver...
echo.
echo Please download manually from:
echo https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.11.1/mongodb-driver-sync-4.11.1.jar
echo https://repo1.maven.org/maven2/org/mongodb/bson/4.11.1/bson-4.11.1.jar
echo https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.11.1/mongodb-driver-core-4.11.1.jar
echo.
echo Save all three JAR files to the 'lib' folder
echo.
echo Alternatively, use PowerShell to download automatically:
echo.

REM Try to download using PowerShell if available
where powershell >nul 2>nul
if %ERRORLEVEL% EQU 0 (
    echo Would you like to download automatically using PowerShell? (Y/N)
    set /p choice="> "
    if /i "%choice%"=="Y" (
        echo.
        echo Downloading mongodb-driver-sync-4.11.1.jar...
        powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-sync/4.11.1/mongodb-driver-sync-4.11.1.jar' -OutFile 'lib\mongodb-driver-sync-4.11.1.jar'"
        
        echo Downloading bson-4.11.1.jar...
        powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/mongodb/bson/4.11.1/bson-4.11.1.jar' -OutFile 'lib\bson-4.11.1.jar'"
        
        echo Downloading mongodb-driver-core-4.11.1.jar...
        powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/mongodb/bson-record-codec/4.11.1/bson-record-codec-4.11.1.jar' -OutFile 'lib\bson-record-codec-4.11.1.jar'"
        
        powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/mongodb/mongodb-driver-core/4.11.1/mongodb-driver-core-4.11.1.jar' -OutFile 'lib\mongodb-driver-core-4.11.1.jar'"
        
        echo.
        echo ========================================
        echo  Download Complete!
        echo ========================================
        echo.
        echo JAR files saved to lib folder:
        dir /b lib\*.jar
    )
) else (
    echo PowerShell not found. Please download manually.
)

echo.
pause
