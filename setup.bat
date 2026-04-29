@echo off
REM Setup script for Product Inventory MS

echo.
echo ==========================================
echo Product Inventory MS - Setup Script
echo ==========================================
echo.

REM Check Java
echo Checking Java...
java -version >nul 2>&1
if errorlevel 1 (
    echo.
    echo ERROR: Java not found. Please install Java 17 or higher
    echo Download from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)
echo OK - Java found
java -version

REM Check Maven
echo.
echo Checking Maven...
mvn -version >nul 2>&1
if errorlevel 1 (
    echo.
    echo ERROR: Maven not found. Please install Maven
    echo Download from: https://maven.apache.org/download.cgi
    pause
    exit /b 1
)
echo OK - Maven found

REM Check MongoDB
echo.
echo Checking MongoDB...
mongosh --version >nul 2>&1
if errorlevel 1 (
    echo.
    echo WARNING: MongoDB not found. Please ensure MongoDB is running on localhost:27017
    echo Download from: https://www.mongodb.com/try/download/community
) else (
    echo OK - MongoDB found
)

REM Build project
echo.
echo ==========================================
echo Building Project...
echo ==========================================
echo.

call mvn clean install

if errorlevel 1 (
    echo.
    echo ERROR: Build failed
    pause
    exit /b 1
)

echo.
echo ==========================================
echo SUCCESS: Build completed successfully!
echo ==========================================
echo.
echo To start the application, run:
echo   mvn spring-boot:run
echo.
echo Application will be available at:
echo   http://localhost:8080
echo.
echo Default Credentials:
echo   Username: admin
echo   Password: admin123
echo.
pause
