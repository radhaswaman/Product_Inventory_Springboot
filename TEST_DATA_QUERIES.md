# 📊 Complete Test Data & Queries

## Sample Product Data

Use these sample products for testing. Copy each product creation command one by one.

### Product 1: iPhone 15
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "iPhone 15",
    "description": "Latest Apple smartphone with A17 Pro chip",
    "price": 999.99,
    "quantity": 50,
    "category": "Electronics",
    "sku": "IPHONE-15-001",
    "createdBy": "admin"
  }'
```

### Product 2: Dell XPS 13
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "Dell XPS 13",
    "description": "Ultrabook laptop with Intel Core i7",
    "price": 1299.99,
    "quantity": 20,
    "category": "Computers",
    "sku": "LAPTOP-DELL-XPS-001",
    "createdBy": "admin"
  }'
```

### Product 3: Logitech Wireless Mouse
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "Logitech Wireless Mouse",
    "description": "Ergonomic wireless mouse with long battery life",
    "price": 29.99,
    "quantity": 100,
    "category": "Accessories",
    "sku": "MOUSE-LOGITECH-001",
    "createdBy": "admin"
  }'
```

### Product 4: Dell 4K Monitor
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "Dell 4K Monitor 27 inch",
    "description": "4K UltraHD monitor with USB-C",
    "price": 599.99,
    "quantity": 15,
    "category": "Accessories",
    "sku": "MONITOR-4K-27-001",
    "createdBy": "admin"
  }'
```

### Product 5: iPad Pro
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "iPad Pro 12.9 inch",
    "description": "Powerful tablet with M2 chip",
    "price": 1099.99,
    "quantity": 25,
    "category": "Electronics",
    "sku": "IPAD-PRO-129-001",
    "createdBy": "admin"
  }'
```

### Product 6: USB-C Cable
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "USB-C Fast Charging Cable",
    "description": "High-speed USB-C cable with 100W charging",
    "price": 19.99,
    "quantity": 200,
    "category": "Accessories",
    "sku": "CABLE-USB-C-001",
    "createdBy": "admin"
  }'
```

---

## Testing Scenarios

### Scenario 1: Create 6 Test Products

1. Run all 6 product creation commands above (copy-paste each one)
2. Verify each returns 201 Created
3. Save the returned product IDs for later use

### Scenario 2: List All Products
```bash
curl -u admin:admin123 http://localhost:8080/api/products
```

Expected: Array of 6 products

### Scenario 3: Search by Category

Electronics products:
```bash
curl -u admin:admin123 http://localhost:8080/api/products/category/Electronics
```
Expected: iPhone 15, iPad Pro

Accessories:
```bash
curl -u admin:admin123 http://localhost:8080/api/products/category/Accessories
```
Expected: Mouse, Monitor, Cable

Computers:
```bash
curl -u admin:admin123 http://localhost:8080/api/products/category/Computers
```
Expected: Dell XPS 13

### Scenario 4: Search by Name
```bash
curl -u admin:admin123 "http://localhost:8080/api/products/search?name=Dell"
```
Expected: Dell XPS 13, Dell 4K Monitor

```bash
curl -u admin:admin123 "http://localhost:8080/api/products/search?name=iPhone"
```
Expected: iPhone 15

### Scenario 5: Filter by Price Range

Budget products (<$50):
```bash
curl -u admin:admin123 "http://localhost:8080/api/products/price-range?minPrice=0&maxPrice=50"
```
Expected: Mouse, Cable

Mid-range ($100-$600):
```bash
curl -u admin:admin123 "http://localhost:8080/api/products/price-range?minPrice=100&maxPrice=600"
```
Expected: Monitor, Plus others

Premium (>$1000):
```bash
curl -u admin:admin123 "http://localhost:8080/api/products/price-range?minPrice=1000&maxPrice=10000"
```
Expected: iPad Pro, and others over $1000

### Scenario 6: Get by SKU
```bash
curl -u admin:admin123 http://localhost:8080/api/products/sku/IPHONE-15-001
```
Expected: iPhone 15 product details

### Scenario 7: Update Product Price

First, get a product ID from list, then:
```bash
curl -X PUT http://localhost:8080/api/products/{PRODUCT_ID} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"price": 899.99}'
```

Verify with:
```bash
curl -u admin:admin123 http://localhost:8080/api/products/{PRODUCT_ID}
```

### Scenario 8: Update Product Quantity
```bash
curl -X PUT http://localhost:8080/api/products/{PRODUCT_ID} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"quantity": 75}'
```

### Scenario 9: Get Product Count
```bash
curl -u admin:admin123 http://localhost:8080/api/products/stats/count
```
Expected: "Total products: 6"

### Scenario 10: Delete a Product
```bash
curl -X DELETE http://localhost:8080/api/products/{PRODUCT_ID} -u admin:admin123
```
Expected: "Product deleted successfully"

Verify deletion:
```bash
curl -u admin:admin123 http://localhost:8080/api/products/stats/count
```
Expected: "Total products: 5"

---

## MongoDB Queries (Direct Access)

Connect to MongoDB and run these queries:

```bash
mongosh
use product_inventory
```

### Query 1: View All Products
```javascript
db.products.find().pretty()
```

### Query 2: Count Total Products
```javascript
db.products.countDocuments()
```

### Query 3: Find by Category
```javascript
db.products.find({category: "Electronics"}).pretty()
```

### Query 4: Find by Price Range
```javascript
db.products.find({price: {$gte: 100, $lte: 1000}}).pretty()
```

### Query 5: Find by SKU
```javascript
db.products.findOne({sku: "IPHONE-15-001"})
```

### Query 6: Search by Name (case-insensitive)
```javascript
db.products.find({name: {$regex: "iPhone", $options: "i"}}).pretty()
```

### Query 7: Find by Status
```javascript
db.products.find({status: "ACTIVE"}).pretty()
```

### Query 8: Update Price
```javascript
db.products.updateOne(
  {sku: "IPHONE-15-001"},
  {$set: {price: 999.99, updatedAt: new Date()}}
)
```

### Query 9: Delete Product
```javascript
db.products.deleteOne({sku: "MOUSE-LOGITECH-001"})
```

### Query 10: Get Statistics
```javascript
db.products.stats()
db.products.aggregate([
  {$group: {_id: "$category", count: {$sum: 1}, avgPrice: {$avg: "$price"}}}
])
```

### Query 11: Find Products with Low Stock
```javascript
db.products.find({quantity: {$lt: 20}}).pretty()
```

### Query 12: Sort Products by Price
```javascript
db.products.find().sort({price: -1}).pretty()
```

---

## Complete Test Workflow

Copy and paste these commands in order to test everything:

### Step 1: Health Check
```bash
curl http://localhost:8080/api/products/health
```

### Step 2: Create Products (Run 6 times)
```bash
# Run all 6 product creation commands from above
# Copy Product 1, 2, 3, 4, 5, 6
```

### Step 3: List All
```bash
curl -u admin:admin123 http://localhost:8080/api/products
```

### Step 4: Get First Product ID
```bash
# Save the first product ID from the previous response
# Call it: {FIRST_PRODUCT_ID}
```

### Step 5: Get Single Product
```bash
curl -u admin:admin123 http://localhost:8080/api/products/{FIRST_PRODUCT_ID}
```

### Step 6: Search Electronics
```bash
curl -u admin:admin123 http://localhost:8080/api/products/category/Electronics
```

### Step 7: Find Cheap Products
```bash
curl -u admin:admin123 "http://localhost:8080/api/products/price-range?minPrice=0&maxPrice=50"
```

### Step 8: Update First Product
```bash
curl -X PUT http://localhost:8080/api/products/{FIRST_PRODUCT_ID} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"price": 899.99, "quantity": 60}'
```

### Step 9: Verify Update
```bash
curl -u admin:admin123 http://localhost:8080/api/products/{FIRST_PRODUCT_ID}
```

### Step 10: Get Count
```bash
curl -u admin:admin123 http://localhost:8080/api/products/stats/count
```

### Step 11: Delete Last Product (optional)
```bash
# Get last product ID from list
curl -X DELETE http://localhost:8080/api/products/{LAST_PRODUCT_ID} -u admin:admin123
```

### Step 12: Verify Deletion
```bash
curl -u admin:admin123 http://localhost:8080/api/products/stats/count
```

---

## Expected Results Summary

| Operation | Expected Result |
|-----------|-----------------|
| Health Check | "Product Inventory Service is running" |
| Create Product | 201 Created, returns product |
| List All (6 created) | 200 OK, 6 products array |
| Search Category | 200 OK, filtered products |
| Price Range | 200 OK, price-filtered products |
| Get by SKU | 200 OK, single product |
| Update | 200 OK, updated product |
| Count (6 products) | "Total products: 6" |
| Delete | 200 OK, deletion message |
| Count (after delete) | "Total products: 5" |

---

## Authentication Test

### Test 1: Without Credentials (Should Fail)
```bash
curl http://localhost:8080/api/products
```
Expected: 401 Unauthorized

### Test 2: With Wrong Credentials (Should Fail)
```bash
curl -u wronguser:wrongpass http://localhost:8080/api/products
```
Expected: 401 Unauthorized

### Test 3: With Admin Credentials (Should Work)
```bash
curl -u admin:admin123 http://localhost:8080/api/products
```
Expected: 200 OK, products list

### Test 4: With User Credentials (Should Work)
```bash
curl -u user:user123 http://localhost:8080/api/products
```
Expected: 200 OK, products list

### Test 5: Public Endpoint (Should Work)
```bash
curl http://localhost:8080/api/products/health
```
Expected: 200 OK, "Product Inventory Service is running"

---

## Performance Testing

### Create 100 Products
```bash
for i in {1..100}; do
  curl -X POST http://localhost:8080/api/products \
    -H "Content-Type: application/json" \
    -u admin:admin123 \
    -d "{\"name\":\"Product $i\",\"price\":$((RANDOM % 1000)),\"quantity\":$((RANDOM % 100)),\"category\":\"Test\",\"sku\":\"SKU-$i\"}"
done
```

### Get Count
```bash
curl -u admin:admin123 http://localhost:8080/api/products/stats/count
```

---

## Cleanup (Optional)

Delete all products (one by one or use MongoDB):

```bash
# Via MongoDB (faster for many products)
mongosh
use product_inventory
db.products.deleteMany({})
```

---

## Next Steps

1. ✅ Run health check
2. ✅ Create sample products
3. ✅ Test all search/filter operations
4. ✅ Test CRUD operations
5. ✅ Verify authentication
6. ✅ Check MongoDB data

---

**Happy Testing! 🎉**
