# Quick Start Guide

## 1️⃣ Prerequisites Check

Verify you have:
- Java 17+ installed: `java -version`
- Maven installed: `mvn -version`
- MongoDB running on localhost:27017

## 2️⃣ Start MongoDB (if not running)

### Option A: Local Installation
```bash
# Windows: MongoDB should auto-start as service
# Check: Open mongosh in terminal, should connect
```

### Option B: Docker
```bash
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

## 3️⃣ Build & Run Application

Navigate to project directory:
```bash
cd Product_Inventory_MS
```

Build project:
```bash
mvn clean install
```

Run application:
```bash
mvn spring-boot:run
```

**Expected Output:**
```
...
Started ProductInventoryMSApplication in 5.234 seconds
```

Application will be available at: `http://localhost:8080`

## 4️⃣ Test in Postman

### Method 1: Import Collection (Recommended)
1. Open Postman
2. Click **Import**
3. Select `postman_collection.json`
4. All requests are pre-configured!

### Method 2: Manual Testing

**1. Health Check (No Auth):**
```
GET http://localhost:8080/api/products/health
```
Should return: `"Product Inventory Service is running"`

**2. Create a Product:**
```
POST http://localhost:8080/api/products
```
Auth: Basic Auth → admin / admin123

Body:
```json
{
  "name": "Laptop",
  "price": 1299.99,
  "quantity": 20,
  "category": "Computers",
  "sku": "LAPTOP-001",
  "description": "High-performance laptop",
  "createdBy": "admin"
}
```

**3. Get All Products:**
```
GET http://localhost:8080/api/products
```
Auth: Basic Auth → admin / admin123

**4. Search Products:**
```
GET http://localhost:8080/api/products/search?name=Laptop
```
Auth: Basic Auth → admin / admin123

## 5️⃣ Default Credentials

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| user | user123 | USER |

## 6️⃣ Verify MongoDB Data

Open MongoDB Compass or mongosh:
```bash
mongosh
use product_inventory
db.products.find().pretty()
```

## Common Issues

❌ **Port 8080 already in use:**
- Change in `application.yml`: `server.port: 8081`

❌ **MongoDB connection error:**
- Ensure MongoDB is running
- Check: `mongosh` command should work

❌ **401 Unauthorized:**
- Add Basic Auth in Postman
- Username: `admin`, Password: `admin123`

❌ **Build fails:**
```bash
mvn clean install -U
```

## Project Structure

```
Product_Inventory_MS/
├── pom.xml (Dependencies)
├── src/
│   ├── main/java/com/inventory/
│   │   ├── ProductInventoryMSApplication.java
│   │   ├── controller/ (REST APIs)
│   │   ├── service/ (Business Logic)
│   │   ├── repository/ (MongoDB queries)
│   │   ├── model/ (Product entity)
│   │   └── config/ (Security config)
│   └── main/resources/
│       └── application.yml (Configuration)
├── postman_collection.json
└── README.md
```

## Test Workflow

1. ✅ Start MongoDB
2. ✅ Run application
3. ✅ Test health endpoint
4. ✅ Create a product
5. ✅ Get all products
6. ✅ Search products
7. ✅ Update product
8. ✅ Delete product

---

**Everything is ready! Start testing now! 🚀**
