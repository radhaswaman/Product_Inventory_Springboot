# 🎯 Installation & Verification Script

## Automatic Verification

Run this script to verify all components are installed:

```powershell
# PowerShell Script for Windows

Write-Host "========================================"
Write-Host "Verifying Product Inventory MS Setup"
Write-Host "========================================"
Write-Host ""

# Check Java
Write-Host "1. Checking Java..."
$javaCheck = java -version 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Java found: $($javaCheck[0])"
} else {
    Write-Host "❌ Java NOT found. Install from: https://www.oracle.com/java/"
}
Write-Host ""

# Check Maven
Write-Host "2. Checking Maven..."
$mavenCheck = mvn -version 2>&1 | Select-Object -First 1
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Maven found: $mavenCheck"
} else {
    Write-Host "❌ Maven NOT found. Install from: https://maven.apache.org/"
}
Write-Host ""

# Check MongoDB
Write-Host "3. Checking MongoDB..."
$mongoCheck = mongosh --version 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ MongoDB found: $mongoCheck"
} else {
    Write-Host "⚠️  MongoDB not found. Install from: https://www.mongodb.com/"
    Write-Host "   Or use Docker: docker run -d -p 27017:27017 mongo"
}
Write-Host ""

# Check Docker (Optional)
Write-Host "4. Checking Docker (Optional)..."
$dockerCheck = docker --version 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Docker found: $dockerCheck"
    Write-Host "   You can use docker-compose: docker-compose up -d"
} else {
    Write-Host "ℹ️  Docker not found (optional). Install from: https://www.docker.com/"
}
Write-Host ""

# Check Git (Optional)
Write-Host "5. Checking Git (Optional)..."
$gitCheck = git --version 2>&1
if ($LASTEXITCODE -eq 0) {
    Write-Host "✅ Git found: $gitCheck"
} else {
    Write-Host "ℹ️  Git not found (optional). Install from: https://git-scm.com/"
}
Write-Host ""

Write-Host "========================================"
Write-Host "✅ Verification Complete!"
Write-Host "========================================"
Write-Host ""
Write-Host "Next Steps:"
Write-Host "1. Ensure MongoDB is running"
Write-Host "2. cd Product_Inventory_MS"
Write-Host "3. mvn clean install"
Write-Host "4. mvn spring-boot:run"
Write-Host ""
```

## Manual Verification Checklist

### ✅ Prerequisites
- [ ] Java 17+: `java -version`
- [ ] Maven: `mvn -version`
- [ ] MongoDB: `mongosh` (or Docker: `docker run -d -p 27017:27017 mongo`)

### ✅ Project Setup
- [ ] Navigate to: `Product_Inventory_MS`
- [ ] Run: `mvn clean install`
- [ ] No build errors

### ✅ Application Start
- [ ] Run: `mvn spring-boot:run`
- [ ] See: "Tomcat started on port(s): 8080"
- [ ] No connection errors

### ✅ API Testing
- [ ] Health check: `curl http://localhost:8080/api/products/health`
- [ ] Returns: `"Product Inventory Service is running"`
- [ ] Get all: `curl -u admin:admin123 http://localhost:8080/api/products`
- [ ] Returns: JSON array (empty or with products)

### ✅ Authentication
- [ ] Works with admin:admin123
- [ ] Works with user:user123
- [ ] 401 without credentials

### ✅ CRUD Operations
- [ ] ✅ CREATE: Can POST new product
- [ ] ✅ READ: Can GET all products
- [ ] ✅ UPDATE: Can PUT to update product
- [ ] ✅ DELETE: Can DELETE a product

### ✅ Advanced Features
- [ ] Search by name works
- [ ] Filter by category works
- [ ] Filter by price range works
- [ ] Filter by status works

---

## Troubleshooting During Setup

### Problem: "Java not found"
```powershell
# Solution: Install Java 17
# Download from: https://www.oracle.com/java/technologies/downloads/
# Or use:
winget install Oracle.JavaRuntimeEnvironment
```

### Problem: "Maven not found"
```powershell
# Solution: Install Maven
# Download from: https://maven.apache.org/download.cgi
# Or use:
choco install maven
```

### Problem: "MongoDB connection refused"
```powershell
# Solution A: Use Docker
docker run -d -p 27017:27017 --name mongodb mongo:latest

# Solution B: Use Docker Compose
docker-compose up -d

# Solution C: Install locally
# Download from: https://www.mongodb.com/try/download/community
```

### Problem: "Port 8080 already in use"
```yaml
# Edit: src/main/resources/application.yml
server:
  port: 8081  # Change to different port
```

### Problem: "Build failed"
```powershell
# Clear cache and rebuild
mvn clean install -U
```

---

## One-Command Setup (Docker)

```bash
# If you have Docker and Docker Compose installed:
docker-compose up -d

# Wait 10 seconds for MongoDB to start
# Then run application:
mvn spring-boot:run

# Application will connect to MongoDB in Docker
```

---

## Post-Setup Verification

After setup, verify everything works:

### Test 1: Health Check
```bash
curl http://localhost:8080/api/products/health
# Expected: "Product Inventory Service is running"
```

### Test 2: Create Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"name":"Test","price":100,"quantity":10,"category":"Test","sku":"TEST-001"}'
# Expected: 201 Created with product details
```

### Test 3: List Products
```bash
curl -u admin:admin123 http://localhost:8080/api/products
# Expected: 200 OK with products array
```

### Test 4: MongoDB Connection
```bash
mongosh
use product_inventory
db.products.find().pretty()
# Expected: Can see created products
```

---

## Environment Configuration

### MongoDB URI
```yaml
# Local (default)
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/product_inventory

# Docker
spring:
  data:
    mongodb:
      uri: mongodb://mongodb:27017/product_inventory

# MongoDB Atlas (Cloud)
spring:
  data:
    mongodb:
      uri: mongodb+srv://username:password@cluster.mongodb.net/product_inventory
```

### Application Port
```yaml
# Default: 8080
server:
  port: 8080

# Change if needed
server:
  port: 8081
```

---

## Ready to Go! ✅

Once verification passes, you can:

1. **Test with Postman**
   - Import: `postman_collection.json`
   - Start testing all endpoints

2. **Test with cURL**
   - Follow examples in: `TESTING_GUIDE.md`

3. **Review Code**
   - See: `ARCHITECTURE.md` for detailed explanation

4. **Deploy**
   - Locally: `mvn spring-boot:run`
   - Docker: `docker build -t product-inventory . && docker run -p 8080:8080 product-inventory`
   - Production: Package JAR and deploy

---

## Support Resources

- **Main Guide:** README.md
- **Quick Start:** QUICK_START.md
- **Testing:** TESTING_GUIDE.md
- **Architecture:** ARCHITECTURE.md
- **Project Index:** INDEX.md

---

**Setup Complete! Start Building! 🚀**
