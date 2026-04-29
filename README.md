# Product Inventory Management System

A Spring Boot-based REST API application for managing product inventory using MongoDB with Spring Security Basic Authentication.

## Features

- ✅ Full CRUD operations for products
- ✅ MongoDB database integration
- ✅ Spring Security with Basic Authentication
- ✅ RESTful API endpoints
- ✅ Advanced search and filtering
- ✅ Input validation
- ✅ Error handling

## Prerequisites

Before running the application, ensure you have:

1. **Java 17 or higher** - [Download](https://www.oracle.com/java/technologies/downloads/#java17)
2. **Maven 3.6+** - [Download](https://maven.apache.org/download.cgi)
3. **MongoDB** - [Download Community Edition](https://www.mongodb.com/try/download/community)
4. **Postman** - [Download](https://www.postman.com/downloads/)

## Installation & Setup

### Step 1: Install and Start MongoDB

**For Windows:**
1. Download MongoDB Community Edition
2. Run the installer and follow the installation wizard
3. MongoDB will typically install as a service and start automatically
4. Verify MongoDB is running on `localhost:27017`

You can also run MongoDB using Docker:
```bash
docker run -d -p 27017:27017 --name mongodb mongo:latest
```

### Step 2: Clone/Download the Project

```bash
cd Product_Inventory_MS
```

### Step 3: Build the Project

```bash
mvn clean install
```

### Step 4: Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:
```bash
mvn clean package
java -jar target/product-inventory-ms-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Authentication

The application uses Basic Authentication with the following default credentials:

### Admin User:
- **Username:** `admin`
- **Password:** `admin123`
- **Role:** ADMIN

### Regular User:
- **Username:** `user`
- **Password:** `user123`
- **Role:** USER

Both users can access the product endpoints. In Postman, use the "Basic Auth" option and enter these credentials.

## API Endpoints

### Base URL
```
http://localhost:8080/api/products
```

### 1. **Health Check** (No Authentication Required)
```
GET /api/products/health
```
Response:
```json
"Product Inventory Service is running"
```

### 2. **Create Product** (POST)
```
POST /api/products
```
Request Body:
```json
{
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 10,
  "category": "Electronics",
  "sku": "LAP-001",
  "createdBy": "admin"
}
```

### 3. **Get All Products** (GET)
```
GET /api/products
```

### 4. **Get Product by ID** (GET)
```
GET /api/products/{id}
```
Example:
```
GET /api/products/507f1f77bcf86cd799439011
```

### 5. **Get Product by SKU** (GET)
```
GET /api/products/sku/{sku}
```
Example:
```
GET /api/products/sku/LAP-001
```

### 6. **Get Products by Category** (GET)
```
GET /api/products/category/{category}
```
Example:
```
GET /api/products/category/Electronics
```

### 7. **Search Products by Name** (GET)
```
GET /api/products/search?name={searchTerm}
```
Example:
```
GET /api/products/search?name=Laptop
```

### 8. **Get Products by Price Range** (GET)
```
GET /api/products/price-range?minPrice={min}&maxPrice={max}
```
Example:
```
GET /api/products/price-range?minPrice=100&maxPrice=1000
```

### 9. **Get Products by Status** (GET)
```
GET /api/products/status/{status}
```
Example:
```
GET /api/products/status/ACTIVE
```

### 10. **Update Product** (PUT)
```
PUT /api/products/{id}
```
Request Body (send only fields to update):
```json
{
  "name": "Updated Laptop",
  "price": 1099.99,
  "quantity": 15
}
```

### 11. **Delete Product** (DELETE)
```
DELETE /api/products/{id}
```
Example:
```
DELETE /api/products/507f1f77bcf86cd799439011
```

### 12. **Get Total Product Count** (GET)
```
GET /api/products/stats/count
```

## Testing with Postman

### Import Postman Collection

1. Open Postman
2. Go to **File** → **Import** 
3. Select the provided `postman_collection.json` file or create requests manually following the examples below

### Manual Testing Steps

#### 1. Set up Authentication in Postman

For each request:
1. Go to the **Authorization** tab
2. Select **Basic Auth**
3. Enter:
   - Username: `admin` (or `user`)
   - Password: `admin123` (or `user123`)

#### 2. Test Create Product (POST)

- **URL:** `http://localhost:8080/api/products`
- **Method:** POST
- **Headers:** 
  ```
  Content-Type: application/json
  ```
- **Body** (raw JSON):
  ```json
  {
    "name": "iPhone 15",
    "description": "Latest Apple smartphone",
    "price": 999.99,
    "quantity": 50,
    "category": "Electronics",
    "sku": "IPHONE-15-001",
    "createdBy": "admin"
  }
  ```

#### 3. Test Get All Products (GET)

- **URL:** `http://localhost:8080/api/products`
- **Method:** GET
- **Authorization:** Basic Auth with admin/admin123

#### 4. Test Update Product (PUT)

- **URL:** `http://localhost:8080/api/products/{id}`
- **Method:** PUT
- **Body**:
  ```json
  {
    "name": "iPhone 15 Pro",
    "price": 1099.99,
    "quantity": 45
  }
  ```

#### 5. Test Delete Product (DELETE)

- **URL:** `http://localhost:8080/api/products/{id}`
- **Method:** DELETE
- **Authorization:** Basic Auth

### Sample Test Scenarios

**Test 1: Create Multiple Products**
```bash
POST http://localhost:8080/api/products
```

Product 1:
```json
{
  "name": "Laptop",
  "description": "Dell XPS 13",
  "price": 1299.99,
  "quantity": 20,
  "category": "Computers",
  "sku": "LAPTOP-DELL-XPS",
  "createdBy": "admin"
}
```

Product 2:
```json
{
  "name": "Mouse",
  "description": "Wireless Mouse",
  "price": 29.99,
  "quantity": 100,
  "category": "Accessories",
  "sku": "MOUSE-WIRELESS-001",
  "createdBy": "admin"
}
```

**Test 2: Search by Name**
```
GET http://localhost:8080/api/products/search?name=Laptop
```

**Test 3: Filter by Price Range**
```
GET http://localhost:8080/api/products/price-range?minPrice=20&maxPrice=100
```

**Test 4: Get by Category**
```
GET http://localhost:8080/api/products/category/Accessories
```

## Project Structure

```
Product_Inventory_MS/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/inventory/
│   │   │   ├── ProductInventoryMSApplication.java
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── model/
│   │   │   │   └── Product.java
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java
│   │   │   ├── service/
│   │   │   │   └── ProductService.java
│   │   │   └── controller/
│   │   │       └── ProductController.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
│       └── java/com/inventory/
│           └── ProductInventoryMSApplicationTests.java
└── README.md
```

## Key Components

### 1. **Product Entity** (MongoDB Document)
- Stores product information
- Fields: id, name, description, price, quantity, category, sku, status, timestamps, audit info

### 2. **ProductRepository**
- Extends `MongoRepository`
- Custom query methods for filtering and searching

### 3. **ProductService**
- Business logic layer
- CRUD operations and advanced queries

### 4. **ProductController**
- REST API endpoints
- Request validation and error handling

### 5. **SecurityConfig**
- Spring Security configuration
- Basic Authentication setup
- User details and password encoding

## Environment Variables

You can override MongoDB connection in `application.yml`:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/product_inventory
```

For remote MongoDB:
```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://username:password@cluster.mongodb.net/product_inventory
```

## Troubleshooting

### MongoDB Connection Error
- Ensure MongoDB is running: `mongosh` should connect without errors
- Check MongoDB URI in `application.yml`

### Authentication Failed in Postman
- Verify credentials (admin/admin123 or user/user123)
- Check Basic Auth is selected
- Ensure Authorization tab is configured

### Port Already in Use
- Change port in `application.yml`: `server.port: 8081`

### Build Issues
- Clear Maven cache: `mvn clean install`
- Update Maven: `mvn -version`

## Default Test Credentials

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | admin123 |
| User | user | user123 |

## Response Examples

### Success Response (201 Created)
```json
{
  "id": "507f1f77bcf86cd799439011",
  "name": "Laptop",
  "description": "High-performance laptop",
  "price": 999.99,
  "quantity": 10,
  "category": "Electronics",
  "sku": "LAP-001",
  "status": "ACTIVE",
  "createdAt": "2024-04-29T10:30:00",
  "updatedAt": "2024-04-29T10:30:00",
  "createdBy": "admin"
}
```

### Error Response (400 Bad Request)
```json
"Product price must be greater than 0"
```

### Error Response (404 Not Found)
```json
"Product not found with ID: 507f1f77bcf86cd799439011"
```

## Additional Notes

- All timestamps are in ISO 8601 format
- Product IDs are auto-generated MongoDB ObjectIds
- Price must be greater than 0
- SKU must be unique (can be enhanced with unique constraint)
- Status defaults to "ACTIVE"

## Support

For issues or questions, check:
1. MongoDB is running
2. Java version is 17+
3. All dependencies are installed
4. Spring Boot version is 3.1.5+

---

**Happy Testing! 🚀**
