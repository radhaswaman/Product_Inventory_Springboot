# 🎉 GETTING STARTED - Product Inventory Management System

Welcome! This document will get you up and running in **5 minutes**.

---

## ✨ What You Have

A **production-ready Spring Boot application** that:
- ✅ Manages product inventory
- ✅ Uses MongoDB for data storage
- ✅ Has Spring Security with Basic Authentication
- ✅ Provides 12 REST API endpoints
- ✅ Includes Postman collection for testing
- ✅ Comes with complete documentation

---

## 🚀 5-Minute Quick Start

### 1️⃣ Check Prerequisites (1 minute)

```bash
# Check Java 17+
java -version

# Check Maven
mvn -version

# Check/Start MongoDB
mongosh
# If not installed, use Docker:
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

### 2️⃣ Build Project (2 minutes)

```bash
cd Product_Inventory_MS
mvn clean install
```

### 3️⃣ Start Application (1 minute)

```bash
mvn spring-boot:run
```

**Expected output:**
```
...
Tomcat started on port(s): 8080 (http)
Started ProductInventoryMSApplication in X.XXX seconds
```

### 4️⃣ Verify It Works (1 minute)

```bash
# Health check (no auth needed)
curl http://localhost:8080/api/products/health

# Should return:
# "Product Inventory Service is running"
```

✅ **You're ready to go!**

---

## 🔐 Login Credentials

Use these to test the APIs:

```
Username: admin
Password: admin123

OR

Username: user
Password: user123
```

---

## 🧪 Test Your First API

### Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "iPhone 15",
    "description": "Latest smartphone",
    "price": 999.99,
    "quantity": 50,
    "category": "Electronics",
    "sku": "IPHONE-001",
    "createdBy": "admin"
  }'
```

### Get All Products
```bash
curl -u admin:admin123 http://localhost:8080/api/products
```

**That's it! You have CRUD working! 🎉**

---

## 📱 Use Postman (Easier Way)

1. **Download**: https://www.postman.com/downloads/
2. **Import**: File → Import → Select `postman_collection.json`
3. **Set Auth**: Basic Auth → admin / admin123
4. **Click Send** on any endpoint

All 12 endpoints are pre-configured!

---

## 📍 What's Available

### 12 API Endpoints
✅ Create Product (POST)
✅ Get All Products (GET)
✅ Get by ID (GET)
✅ Search by Name (GET)
✅ Filter by Category (GET)
✅ Filter by Price Range (GET)
✅ Filter by Status (GET)
✅ Get by SKU (GET)
✅ Update Product (PUT)
✅ Delete Product (DELETE)
✅ Count Products (GET)
✅ Health Check (GET)

### Complete Documentation
✅ README.md - Full guide
✅ QUICK_START.md - Setup guide
✅ TESTING_GUIDE.md - Testing examples
✅ ARCHITECTURE.md - Technical details
✅ TEST_DATA_QUERIES.md - Sample data
✅ CHEAT_SHEET.md - Commands reference

---

## 🎯 Try These Next

### 1. Create Multiple Products
Use commands from `TEST_DATA_QUERIES.md` to create 6 sample products

### 2. Search & Filter
```bash
# Search by name
curl -u admin:admin123 "http://localhost:8080/api/products/search?name=iPhone"

# Filter by category
curl -u admin:admin123 http://localhost:8080/api/products/category/Electronics

# Filter by price
curl -u admin:admin123 "http://localhost:8080/api/products/price-range?minPrice=100&maxPrice=1000"
```

### 3. Update a Product
```bash
# Replace {id} with real product ID
curl -X PUT http://localhost:8080/api/products/{id} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"price": 899.99, "quantity": 60}'
```

### 4. Delete a Product
```bash
curl -X DELETE http://localhost:8080/api/products/{id} -u admin:admin123
```

---

## 📊 MongoDB Access

View your data directly in MongoDB:

```bash
mongosh
use product_inventory
db.products.find().pretty()
```

---

## 🐳 Docker Option

If you prefer Docker:

```bash
# Start with docker-compose (includes MongoDB)
docker-compose up -d

# Application will connect automatically
mvn spring-boot:run

# View MongoDB GUI at http://localhost:8081
```

---

## 📚 Documentation Index

| Document | Purpose | Read Time |
|----------|---------|-----------|
| **INDEX.md** | Navigation guide | 5 min |
| **README.md** | Complete guide | 15 min |
| **QUICK_START.md** | Fast setup | 5 min |
| **TESTING_GUIDE.md** | Testing reference | 10 min |
| **ARCHITECTURE.md** | System design | 15 min |
| **TEST_DATA_QUERIES.md** | Sample data | 10 min |
| **CHEAT_SHEET.md** | Commands quick ref | 5 min |

---

## ⚡ Common Tasks

### "How do I change the port?"
Edit `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

### "How do I connect to remote MongoDB?"
Edit `src/main/resources/application.yml`:
```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://user:pass@cluster.mongodb.net/database
```

### "How do I deploy to production?"
```bash
mvn clean package -DskipTests
java -jar target/product-inventory-ms-1.0.0.jar
```

### "How do I create a Docker image?"
```bash
docker build -t product-inventory:1.0 .
docker run -p 8080:8080 product-inventory:1.0
```

---

## ❓ Need Help?

### Getting Started Issues?
→ See **QUICK_START.md**

### Want to understand the code?
→ Read **ARCHITECTURE.md**

### Testing/API questions?
→ Check **TESTING_GUIDE.md**

### Commands cheat sheet?
→ Use **CHEAT_SHEET.md**

### Specific endpoint help?
→ See **README.md** API Endpoints section

---

## ✅ Verification Checklist

Before moving forward:

- [ ] Java 17+ installed
- [ ] Maven installed
- [ ] MongoDB running (or Docker started)
- [ ] Project built successfully
- [ ] Application starts on port 8080
- [ ] Health check returns success
- [ ] Can create a product
- [ ] Can retrieve products
- [ ] Authentication works with admin:admin123

---

## 🎓 Learning Path

### Beginner (30 minutes)
1. Read QUICK_START.md
2. Run health check
3. Create one product in Postman
4. Retrieve products
5. Read CHEAT_SHEET.md

### Intermediate (1 hour)
1. Read README.md
2. Create 6 test products
3. Test all endpoints in Postman
4. Try search/filter endpoints
5. Test CRUD operations

### Advanced (2 hours)
1. Read ARCHITECTURE.md
2. Review source code
3. Understand data flow
4. Set up Docker
5. Deploy to production

---

## 🚨 Troubleshooting

| Error | Solution |
|-------|----------|
| **Java not found** | Install Java 17+ from oracle.com/java |
| **Maven not found** | Install Maven from maven.apache.org |
| **MongoDB connection failed** | Start MongoDB or use `docker run -d -p 27017:27017 mongo` |
| **Port 8080 in use** | Change port in `application.yml` to 8081 |
| **401 Unauthorized** | Add Basic Auth: admin:admin123 in Postman |
| **Build fails** | Run `mvn clean install -U` |

---

## 🎯 What's Next?

### Option 1: Start Testing Now
→ Use Postman collection to test all endpoints

### Option 2: Understand the Code
→ Read ARCHITECTURE.md then review source files

### Option 3: Add Custom Features
→ Extend the ProductService or add new endpoints

### Option 4: Deploy to Production
→ Build Docker image and deploy

---

## 📞 Quick Links

- **Postman**: https://www.postman.com/downloads/
- **Java**: https://www.oracle.com/java/
- **Maven**: https://maven.apache.org/
- **MongoDB**: https://www.mongodb.com/
- **Docker**: https://www.docker.com/

---

## 🎉 You're All Set!

Everything is configured and ready. 

**Next Step:** 
1. Make sure MongoDB is running
2. Run `mvn spring-boot:run`
3. Test with Postman or curl
4. Read more documentation as needed

---

## ⭐ Pro Tips

1. **Use Postman** - Much easier than manual cURL
2. **Keep MongoDB running** - Ensure it doesn't stop
3. **Use Docker** - Easier setup and consistent environment
4. **Check logs** - Application logs show what's happening
5. **Read docs** - Each document has specific info

---

## 🏁 Main Entry Points

- **Start here**: This file (you are here!)
- **Quick setup**: QUICK_START.md
- **Full guide**: README.md
- **Testing**: TESTING_GUIDE.md
- **Code review**: ARCHITECTURE.md
- **Navigation**: INDEX.md

---

## 🎊 Final Notes

This is a **complete, production-ready application**. Everything you need is included:
- ✅ Source code
- ✅ Configuration
- ✅ Documentation
- ✅ Test collection
- ✅ Docker support
- ✅ Setup scripts

**No additional setup needed. Just run and test!**

---

**Happy Building! Let's get started! 🚀**

---

*Last Updated: April 2026 | Status: ✅ Production Ready | Version: 1.0.0*
