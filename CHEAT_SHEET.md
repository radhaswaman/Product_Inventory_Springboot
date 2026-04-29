# ⚡ Quick Command Cheat Sheet

## 🚀 Startup Commands

### Start MongoDB (Docker)
```bash
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

### Start Application
```bash
cd Product_Inventory_MS
mvn spring-boot:run
```

### Build Application
```bash
mvn clean install
```

### Run Tests
```bash
mvn test
```

---

## 🔑 Authentication

### Admin User
```
Username: admin
Password: admin123
```

### Regular User
```
Username: user
Password: user123
```

### cURL with Auth
```bash
curl -u admin:admin123 http://localhost:8080/api/products
```

---

## 📝 API Quick Reference

### Health Check (No Auth)
```bash
GET http://localhost:8080/api/products/health
```

### Create Product
```bash
POST http://localhost:8080/api/products
Body: {"name":"...", "price":999.99, "quantity":50, "category":"...", "sku":"...", "description":"..."}
Auth: admin:admin123
```

### Get All Products
```bash
GET http://localhost:8080/api/products
Auth: admin:admin123
```

### Get by ID
```bash
GET http://localhost:8080/api/products/{id}
Auth: admin:admin123
```

### Get by SKU
```bash
GET http://localhost:8080/api/products/sku/{sku}
Auth: admin:admin123
```

### Search by Name
```bash
GET http://localhost:8080/api/products/search?name={search_term}
Auth: admin:admin123
```

### Filter by Category
```bash
GET http://localhost:8080/api/products/category/{category}
Auth: admin:admin123
```

### Filter by Price Range
```bash
GET http://localhost:8080/api/products/price-range?minPrice={min}&maxPrice={max}
Auth: admin:admin123
```

### Filter by Status
```bash
GET http://localhost:8080/api/products/status/{status}
Auth: admin:admin123
```

### Update Product
```bash
PUT http://localhost:8080/api/products/{id}
Body: {"field":"value", ...}
Auth: admin:admin123
```

### Delete Product
```bash
DELETE http://localhost:8080/api/products/{id}
Auth: admin:admin123
```

### Get Product Count
```bash
GET http://localhost:8080/api/products/stats/count
Auth: admin:admin123
```

---

## 💾 MongoDB Commands

### Connect
```bash
mongosh
use product_inventory
```

### View All Products
```javascript
db.products.find().pretty()
```

### Count Products
```javascript
db.products.countDocuments()
```

### Find by Category
```javascript
db.products.find({category: "Electronics"}).pretty()
```

### Find by Price Range
```javascript
db.products.find({price: {$gte: 100, $lte: 1000}}).pretty()
```

### Find by SKU
```javascript
db.products.findOne({sku: "IPHONE-15-001"})
```

### Update Product
```javascript
db.products.updateOne({sku: "IPHONE-15-001"}, {$set: {price: 999.99}})
```

### Delete Product
```javascript
db.products.deleteOne({sku: "IPHONE-15-001"})
```

### Clear All Products
```javascript
db.products.deleteMany({})
```

---

## 🧪 Testing Commands

### Create Sample Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"name":"iPhone","price":999.99,"quantity":50,"category":"Electronics","sku":"IPHONE-001"}'
```

### List All Products
```bash
curl -u admin:admin123 http://localhost:8080/api/products
```

### Search Products
```bash
curl -u admin:admin123 "http://localhost:8080/api/products/search?name=iPhone"
```

### Update Price
```bash
curl -X PUT http://localhost:8080/api/products/{ID} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"price":899.99}'
```

### Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/{ID} -u admin:admin123
```

---

## 🔧 Configuration

### Change Port
Edit `application.yml`:
```yaml
server:
  port: 8081
```

### Change MongoDB URI
Edit `application.yml`:
```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/product_inventory
```

---

## 🐳 Docker Commands

### Build Docker Image
```bash
docker build -t product-inventory:latest .
```

### Run Docker Container
```bash
docker run -p 8080:8080 product-inventory:latest
```

### Docker Compose (Full Stack)
```bash
docker-compose up -d
docker-compose down
```

### View Docker Logs
```bash
docker logs -f container_name
```

---

## 📊 Common Test Scenarios

### Scenario 1: Create & Retrieve
```bash
# Create
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"name":"Test","price":100,"quantity":10,"category":"Test","sku":"TEST-001"}'

# Retrieve by SKU
curl -u admin:admin123 http://localhost:8080/api/products/sku/TEST-001
```

### Scenario 2: Search & Filter
```bash
# By category
curl -u admin:admin123 http://localhost:8080/api/products/category/Electronics

# By price range
curl -u admin:admin123 "http://localhost:8080/api/products/price-range?minPrice=100&maxPrice=1000"

# By name
curl -u admin:admin123 "http://localhost:8080/api/products/search?name=iPhone"
```

### Scenario 3: Update & Delete
```bash
# Update (replace {ID})
curl -X PUT http://localhost:8080/api/products/{ID} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"price":999.99,"quantity":50}'

# Delete
curl -X DELETE http://localhost:8080/api/products/{ID} -u admin:admin123
```

---

## ❌ Error Handling

### 401 Unauthorized
```
Solution: Add Basic Auth credentials
curl -u admin:admin123 http://localhost:8080/api/products
```

### 404 Not Found
```
Solution: Verify product ID exists
curl -u admin:admin123 http://localhost:8080/api/products
```

### 400 Bad Request
```
Solution: Check required fields
- name (required)
- price > 0 (required)
- quantity >= 0 (required)
- category (required)
- sku (required)
```

### 500 Server Error
```
Solution: Check MongoDB connection
mongosh
use product_inventory
```

---

## 📱 Postman Quick Setup

1. **Import Collection**: `postman_collection.json`
2. **Set Auth**: Basic Auth → admin / admin123
3. **Base URL**: http://localhost:8080
4. **All endpoints pre-configured!**

---

## 🎯 Complete Test Flow (Copy-Paste)

```bash
# 1. Health check
curl http://localhost:8080/api/products/health

# 2. Create product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"name":"iPhone","price":999.99,"quantity":50,"category":"Electronics","sku":"IPHONE-001","description":"Test product"}'

# 3. Get all products
curl -u admin:admin123 http://localhost:8080/api/products

# 4. Get count
curl -u admin:admin123 http://localhost:8080/api/products/stats/count

# 5. Search by name
curl -u admin:admin123 "http://localhost:8080/api/products/search?name=iPhone"
```

---

## 📚 Documentation Quick Links

- **README.md** - Complete guide
- **QUICK_START.md** - 5-minute setup
- **TESTING_GUIDE.md** - Testing examples
- **ARCHITECTURE.md** - Technical details
- **TEST_DATA_QUERIES.md** - Test data & queries
- **INDEX.md** - Navigation guide

---

## ⚙️ System Requirements

- Java 17+
- Maven 3.8+
- MongoDB (local or Docker)
- 512MB RAM minimum
- Internet connection (for dependencies)

---

## 🚨 Troubleshooting Quick Tips

| Problem | Fix |
|---------|-----|
| MongoDB not found | `docker run -d -p 27017:27017 mongo` |
| Port 8080 in use | Change `server.port` in `application.yml` |
| Build fails | `mvn clean install -U` |
| Auth fails | Use `admin:admin123` with Basic Auth |
| 404 on endpoint | Verify product exists in MongoDB |

---

## ✅ Verification Checklist

- [ ] MongoDB running
- [ ] Java 17+ installed
- [ ] Maven installed
- [ ] Project built
- [ ] Application started
- [ ] Health endpoint works
- [ ] Can authenticate
- [ ] Can create product
- [ ] Can retrieve product
- [ ] Can update product
- [ ] Can delete product

---

**That's it! You have everything you need! 🚀**
