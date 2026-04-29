# Architecture & Implementation Details

## Project Overview

Product Inventory Management System is a Spring Boot REST API application that manages product inventory using MongoDB as the database. It includes Spring Security with Basic Authentication for secure access.

## Technology Stack

- **Framework:** Spring Boot 3.1.5
- **Language:** Java 17
- **Database:** MongoDB
- **Authentication:** Spring Security (Basic Auth)
- **Build Tool:** Maven
- **API Architecture:** REST
- **JSON Processing:** Jackson

## Architecture Layers

```
┌─────────────────────────────────────────┐
│      REST API Controller Layer           │
│   (ProductController)                   │
├─────────────────────────────────────────┤
│      Service/Business Logic Layer       │
│   (ProductService)                      │
├─────────────────────────────────────────┤
│      Repository/Data Access Layer       │
│   (ProductRepository - MongoRepository) │
├─────────────────────────────────────────┤
│      Database Layer                     │
│   (MongoDB)                             │
└─────────────────────────────────────────┘

         Security Layer (throughout)
    (SecurityConfig - Spring Security)
```

## Component Details

### 1. **Model Layer** (`Product.java`)

MongoDB Document class with following fields:
```java
@Document(collection = "products")
public class Product {
    @Id
    private String id;              // MongoDB ObjectId
    private String name;            // Product name (required)
    private String description;     // Detailed description
    private double price;           // Product price (must be > 0)
    private int quantity;           // Stock quantity
    private String category;        // Product category
    private String sku;             // SKU (required, unique)
    private String status;          // ACTIVE or INACTIVE
    private LocalDateTime createdAt;// Timestamp
    private LocalDateTime updatedAt;// Timestamp
    private String createdBy;       // Audit info
    private String updatedBy;       // Audit info
}
```

**Key Features:**
- Auto-generated MongoDB ObjectId
- Audit trail with timestamps
- Status tracking
- Built-in validation

### 2. **Repository Layer** (`ProductRepository.java`)

Extends `MongoRepository<Product, String>` providing:
- Standard CRUD operations (inherited)
- Custom query methods:
  - `findBySku(String sku)` - Find by product SKU
  - `findByCategory(String category)` - Filter by category
  - `findByStatus(String status)` - Filter by status
  - `findByNameContainingIgnoreCase(String name)` - Search by name
  - `findByPriceBetween(double min, double max)` - Price range filter

### 3. **Service Layer** (`ProductService.java`)

Business logic implementation:

```
createProduct(Product)           → Creates new product with timestamps
getAllProducts()                  → Returns all products
getProductById(String id)         → Finds product by ID
getProductBySku(String sku)       → Finds product by SKU
getProductsByCategory(String)     → Filters by category
getProductsByStatus(String)       → Filters by status
searchProductsByName(String)      → Case-insensitive search
getProductsByPriceRange()         → Range-based filtering
updateProduct(String id, Product) → Partial update with timestamp
deleteProduct(String id)          → Soft/hard delete
getTotalProductCount()            → Returns product count
```

**Features:**
- Input validation
- Timestamp management
- Error handling
- Transaction support ready

### 4. **Controller Layer** (`ProductController.java`)

REST API Endpoints:

| Method | Endpoint | Purpose | Auth |
|--------|----------|---------|------|
| POST | `/api/products` | Create product | ADMIN/USER |
| GET | `/api/products` | Get all products | ADMIN/USER |
| GET | `/api/products/{id}` | Get by ID | ADMIN/USER |
| GET | `/api/products/sku/{sku}` | Get by SKU | ADMIN/USER |
| GET | `/api/products/category/{cat}` | Filter by category | ADMIN/USER |
| GET | `/api/products/search?name=X` | Search by name | ADMIN/USER |
| GET | `/api/products/price-range` | Filter by price | ADMIN/USER |
| GET | `/api/products/status/{status}` | Filter by status | ADMIN/USER |
| PUT | `/api/products/{id}` | Update product | ADMIN/USER |
| DELETE | `/api/products/{id}` | Delete product | ADMIN/USER |
| GET | `/api/products/stats/count` | Product count | ADMIN/USER |
| GET | `/api/products/health` | Health check | PUBLIC |

**Features:**
- Comprehensive error handling
- Input validation
- HTTP status codes
- CORS enabled

### 5. **Security Layer** (`SecurityConfig.java`)

Spring Security Configuration:

```
Authentication:
├── Type: Basic Authentication
├── Users:
│   ├── admin (Role: ADMIN) - admin123
│   └── user (Role: USER) - user123
└── Password: BCrypt encrypted

Authorization:
├── /api/products/health → PUBLIC (no auth)
├── /api/products/** → ADMIN, USER roles required
└── All others → Authenticated

CORS:
├── Allowed Origins: * (all)
├── Methods: GET, POST, PUT, DELETE, OPTIONS
├── Headers: * (all)
└── Max Age: 3600s
```

## Configuration (`application.yml`)

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/product_inventory
      database: product_inventory
  security:
    user:
      name: admin
      password: admin123
server:
  port: 8080
```

## Data Flow

### Create Product Flow:
```
1. Client sends POST request with product data
2. SecurityConfig validates Basic Auth credentials
3. ProductController receives request
4. Input validation (name, price, SKU checks)
5. ProductService.createProduct() called
6. Adds timestamps and default status
7. ProductRepository.save() stores in MongoDB
8. Returns 201 Created with product details
```

### Get Products Flow:
```
1. Client sends GET request
2. SecurityConfig validates authentication
3. ProductController routes to appropriate method
4. ProductService calls ProductRepository
5. MongoDB query executed
6. Results mapped to Product objects
7. Returns 200 OK with product list
```

### Update Product Flow:
```
1. Client sends PUT request with ID and partial data
2. Authentication validated
3. ProductController calls ProductService.updateProduct()
4. Service fetches existing product
5. Merges new data with existing data
6. Updates timestamp
7. Saves to MongoDB
8. Returns 200 OK with updated product
```

### Delete Product Flow:
```
1. Client sends DELETE request with ID
2. Authentication checked
3. ProductController calls ProductService.deleteProduct()
4. Service checks if product exists
5. MongoDB deletion occurs
6. Returns 200 OK confirmation
```

## Security Features

### Basic Authentication
- Username/Password in HTTP Authorization header
- Credentials: Base64 encoded
- Example: `Authorization: Basic YWRtaW46YWRtaW4xMjM=`

### Roles & Access Control
- **ADMIN Role:** Full CRUD access
- **USER Role:** Full CRUD access
- Both can access all endpoints (can be granularly controlled)

### CORS Support
- Allows cross-origin requests
- Configured for all origins (*)
- Supports all HTTP methods

### CSRF Protection
- Disabled for API-friendly REST (CSRF token not required for stateless auth)

## Error Handling

Application returns appropriate HTTP status codes:

```
✅ 200 OK           - Successful GET/PUT/DELETE
✅ 201 Created      - Successful POST
❌ 400 Bad Request  - Invalid input data
❌ 401 Unauthorized - Missing/invalid credentials
❌ 404 Not Found    - Product doesn't exist
❌ 500 Server Error - Unexpected error
```

Error Response Format:
```json
{
  "error": "Product price must be greater than 0"
}
```

## Dependency Injection

Spring automatically injects dependencies:
```java
@Autowired
private ProductRepository productRepository;

@Autowired
private ProductService productService;
```

## MongoDB Integration

### Collection: `products`

Automatically created with:
- Document schema matching Product class
- Auto-indexed `_id` field
- No explicit schema validation

### Sample Document:
```json
{
  "_id": ObjectId("507f1f77bcf86cd799439011"),
  "name": "iPhone 15",
  "description": "Latest Apple smartphone",
  "price": 999.99,
  "quantity": 50,
  "category": "Electronics",
  "sku": "IPHONE-15-001",
  "status": "ACTIVE",
  "createdAt": ISODate("2024-04-29T10:30:00Z"),
  "updatedAt": ISODate("2024-04-29T10:30:00Z"),
  "createdBy": "admin"
}
```

## Testing Strategy

### Unit Testing
- Mock ProductRepository
- Test ProductService business logic
- Verify data transformations

### Integration Testing
- Use embedded MongoDB for testing
- Test full request/response cycle
- Verify database persistence

### Manual Testing (Postman)
- Test all CRUD operations
- Verify authentication
- Test search/filter endpoints
- Validate error responses

## Performance Considerations

1. **Indexing:**
   - Primary: `_id` (auto-indexed)
   - Could add: `sku`, `category`, `status` (custom)

2. **Query Optimization:**
   - Pagination not implemented (can be added)
   - Filtering at database level

3. **Connection Pooling:**
   - MongoDB driver handles connection pool
   - Default: 100 connections

4. **Caching:**
   - Not implemented (can add with @Cacheable)
   - Could cache frequently accessed products

## Scalability Improvements

1. **Add Pagination:**
   ```java
   List<Product> findByCategory(String category, Pageable pageable);
   ```

2. **Implement Caching:**
   ```java
   @Cacheable("products")
   public List<Product> getAllProducts() { ... }
   ```

3. **Add Transactions:**
   ```java
   @Transactional
   public void transferStock(String fromId, String toId) { ... }
   ```

4. **Implement Soft Delete:**
   ```java
   private boolean deleted;
   ```

5. **Add Audit Logging:**
   - Implement AuditingEntityListener
   - Track all changes

## Dependencies Explanation

```xml
spring-boot-starter-web          → REST API support
spring-boot-starter-data-mongodb → MongoDB integration
spring-boot-starter-security     → Security features
spring-security-test             → Security testing
jackson-databind                 → JSON serialization
lombok                           → Reduce boilerplate
```

## Running & Deployment

### Development
```bash
mvn spring-boot:run
```

### Production Build
```bash
mvn clean package -DskipTests
java -jar target/product-inventory-ms-1.0.0.jar
```

### Docker Deployment (Optional)
```dockerfile
FROM openjdk:17-jdk
COPY target/product-inventory-ms-1.0.0.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

**Architecture is designed for scalability and maintainability! 🏗️**
