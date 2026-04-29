#!/bin/bash

echo "=========================================="
echo "Product Inventory MS - Setup Script"
echo "=========================================="

# Check Java
echo "Checking Java..."
if ! command -v java &> /dev/null; then
    echo "❌ Java not found. Please install Java 17+"
    exit 1
fi
java -version

# Check Maven
echo ""
echo "Checking Maven..."
if ! command -v mvn &> /dev/null; then
    echo "❌ Maven not found. Please install Maven"
    exit 1
fi
mvn -version

# Check MongoDB
echo ""
echo "Checking MongoDB..."
if ! command -v mongosh &> /dev/null; then
    echo "⚠️  MongoDB not found. Please start MongoDB manually"
else
    echo "✅ MongoDB found"
fi

# Build project
echo ""
echo "=========================================="
echo "Building Project..."
echo "=========================================="
mvn clean install

if [ $? -eq 0 ]; then
    echo ""
    echo "=========================================="
    echo "✅ Build Successful!"
    echo "=========================================="
    echo ""
    echo "To start the application, run:"
    echo "mvn spring-boot:run"
    echo ""
    echo "Application will be available at:"
    echo "http://localhost:8080"
else
    echo "❌ Build failed"
    exit 1
fi
