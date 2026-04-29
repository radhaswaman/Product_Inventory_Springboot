# API Testing Guide

## Using cURL Commands

All commands use Basic Authentication with `admin:admin123`

### Base URL
```
http://localhost:8080/api/products
```

### 1. Health Check (No Auth Required)
```bash
curl -X GET http://localhost:8080/api/products/health
```

### 2. Create Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "iPhone 15",
    "description": "Latest Apple smartphone",
    "price": 999.99,
    "quantity": 50,
    "category": "Electronics",
    "sku": "IPHONE-15-001",
    "createdBy": "admin"
  }'
```

### 3. Create Multiple Products for Testing
```bash
# Product 2: Laptop
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "Dell XPS 13",
    "description": "Ultrabook laptop",
    "price": 1299.99,
    "quantity": 20,
    "category": "Computers",
    "sku": "LAPTOP-DELL-001",
    "createdBy": "admin"
  }'

# Product 3: Mouse
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "Wireless Mouse",
    "description": "Logitech wireless mouse",
    "price": 29.99,
    "quantity": 100,
    "category": "Accessories",
    "sku": "MOUSE-LOGITECH-001",
    "createdBy": "admin"
  }'

# Product 4: Monitor
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "4K Monitor",
    "description": "Dell 4K UltraHD Monitor",
    "price": 599.99,
    "quantity": 15,
    "category": "Accessories",
    "sku": "MONITOR-4K-001",
    "createdBy": "admin"
  }'
```

### 4. Get All Products
```bash
curl -X GET http://localhost:8080/api/products \
  -u admin:admin123 \
  -H "Accept: application/json"
```

### 5. Get Product by ID
Replace `{id}` with actual MongoDB ObjectId from created product
```bash
curl -X GET http://localhost:8080/api/products/{id} \
  -u admin:admin123
```

### 6. Get Product by SKU
```bash
curl -X GET http://localhost:8080/api/products/sku/IPHONE-15-001 \
  -u admin:admin123
```

### 7. Get Products by Category
```bash
curl -X GET http://localhost:8080/api/products/category/Electronics \
  -u admin:admin123

# Get Accessories
curl -X GET http://localhost:8080/api/products/category/Accessories \
  -u admin:admin123

# Get Computers
curl -X GET http://localhost:8080/api/products/category/Computers \
  -u admin:admin123
```

### 8. Search Products by Name
```bash
# Search for iPhone
curl -X GET "http://localhost:8080/api/products/search?name=iPhone" \
  -u admin:admin123

# Search for Dell
curl -X GET "http://localhost:8080/api/products/search?name=Dell" \
  -u admin:admin123

# Search for Mouse
curl -X GET "http://localhost:8080/api/products/search?name=Mouse" \
  -u admin:admin123
```

### 9. Get Products by Price Range
```bash
# Products between $20 and $100
curl -X GET "http://localhost:8080/api/products/price-range?minPrice=20&maxPrice=100" \
  -u admin:admin123

# Products between $100 and $1500
curl -X GET "http://localhost:8080/api/products/price-range?minPrice=100&maxPrice=1500" \
  -u admin:admin123

# Premium products > $500
curl -X GET "http://localhost:8080/api/products/price-range?minPrice=500&maxPrice=10000" \
  -u admin:admin123
```

### 10. Get Products by Status
```bash
# Get active products
curl -X GET http://localhost:8080/api/products/status/ACTIVE \
  -u admin:admin123

# Get inactive products
curl -X GET http://localhost:8080/api/products/status/INACTIVE \
  -u admin:admin123
```

### 11. Update Product
Replace `{id}` with actual MongoDB ObjectId
```bash
curl -X PUT http://localhost:8080/api/products/{id} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{
    "name": "iPhone 15 Pro",
    "price": 1099.99,
    "quantity": 45,
    "description": "Updated description"
  }'
```

### 12. Delete Product
```bash
curl -X DELETE http://localhost:8080/api/products/{id} \
  -u admin:admin123
```

### 13. Get Total Product Count
```bash
curl -X GET http://localhost:8080/api/products/stats/count \
  -u admin:admin123
```

## Postman Collection

Import `postman_collection.json`:
1. Open Postman
2. Click **Import**
3. Select the `postman_collection.json` file
4. Collection with all endpoints will be loaded
5. Configure Basic Auth for requests (or use collection-level auth)

## Testing Workflow (Step-by-Step)

### Step 1: Create Sample Products
```bash
# Create 4 products using the curl commands above
# Note the IDs returned in responses
```

### Step 2: List All Products
```bash
curl -X GET http://localhost:8080/api/products -u admin:admin123
```

### Step 3: Test Search & Filter
```bash
# By category
curl -X GET http://localhost:8080/api/products/category/Electronics -u admin:admin123

# By price range
curl -X GET "http://localhost:8080/api/products/price-range?minPrice=500&maxPrice=1500" -u admin:admin123

# By name
curl -X GET "http://localhost:8080/api/products/search?name=Dell" -u admin:admin123
```

### Step 4: Update a Product
```bash
# Get ID from previous response
# Update it
curl -X PUT http://localhost:8080/api/products/{id} \
  -H "Content-Type: application/json" \
  -u admin:admin123 \
  -d '{"price": 899.99, "quantity": 60}'
```

### Step 5: Delete a Product
```bash
curl -X DELETE http://localhost:8080/api/products/{id} -u admin:admin123
```

### Step 6: Verify Deletion
```bash
curl -X GET http://localhost:8080/api/products -u admin:admin123
# Should have one less product
```

## Testing with Different Users

### Test with User Role
```bash
curl -X GET http://localhost:8080/api/products \
  -u user:user123
# Should work (USER role has access)
```

### Test Without Credentials
```bash
curl -X GET http://localhost:8080/api/products
# Should return 401 Unauthorized (except /health endpoint)
```

## MongoDB Query Examples

Connect to MongoDB and verify data:

```bash
mongosh
use product_inventory

# View all products
db.products.find().pretty()

# Find by SKU
db.products.findOne({sku: "IPHONE-15-001"})

# Find by category
db.products.find({category: "Electronics"}).pretty()

# Find by price range
db.products.find({price: {$gte: 100, $lte: 1000}}).pretty()

# Count total products
db.products.countDocuments()

# Update product price
db.products.updateOne({sku: "IPHONE-15-001"}, {$set: {price: 1099.99}})

# Delete product
db.products.deleteOne({sku: "MOUSE-LOGITECH-001"})

# Show database statistics
db.products.stats()
```

## Response Status Codes

| Code | Meaning | Example |
|------|---------|---------|
| 200 | OK - Request successful | GET product |
| 201 | Created - Resource created | POST product |
| 400 | Bad Request - Invalid data | Missing required field |
| 401 | Unauthorized - Invalid credentials | Wrong password |
| 404 | Not Found - Resource doesn't exist | Non-existent ID |
| 500 | Server Error | Database connection issue |

## Troubleshooting

### 401 Unauthorized
```bash
# Verify credentials are correct
# Should be: admin:admin123
curl -u admin:admin123 http://localhost:8080/api/products
```

### 404 Not Found
```bash
# Verify the product ID exists
# Get all products first to find valid IDs
curl -u admin:admin123 http://localhost:8080/api/products
```

### Connection Refused
```bash
# Ensure application is running
# Check: http://localhost:8080/api/products/health
```

### MongoDB Connection Error
```bash
# Verify MongoDB is running
mongosh
# Should connect successfully
```

---

**Happy Testing! 🎉**
