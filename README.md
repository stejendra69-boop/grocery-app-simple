# Grocery App (Simple, Spring Boot 3 + H2)

A minimal, **ready-to-run** Grocery Ordering REST API built with Spring Boot 3, H2 (in‑memory DB), and OpenAPI/Swagger UI.

## Features
- List products, filter by category
- Manage cart: add, update quantity, remove, clear
- Checkout order: validates stock, updates inventory, calculates total, clears cart
- H2 in-memory DB with sample data
- Swagger UI docs

## Quick Start
```bash
# requires Java 17+ and Maven
mvn spring-boot:run
```

- API base: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:grocerydb`)

## Key Endpoints

### Products
- `GET /api/products` — all products
- `GET /api/products/{id}` — product by id
- `GET /api/products/category/{category}` — products by category
- `POST /api/products` — create new product (JSON body)

### Cart
- `GET /api/cart/{userId}` — get cart items for a user
- `POST /api/cart/add` — add to cart
  ```json
  { "userId": 1, "productId": 2, "quantity": 3 }
  ```
- `POST /api/cart/update` — update quantity
  ```json
  { "cartItemId": 5, "quantity": 2 }
  ```
- `DELETE /api/cart/item/{cartItemId}` — remove item
- `DELETE /api/cart/clear/{userId}` — clear entire cart

### Orders
- `POST /api/orders/checkout/{userId}` — creates an order from the user's cart, reduces stock, clears cart
- `GET /api/orders/{userId}` — list user's orders

## Notes
- **No authentication** for simplicity. Add Spring Security + JWT when you need it.
- This project uses very simple entities (e.g., `Order` does not store line items). Extend with an `OrderItem` entity if you need detailed order history.

## Build a Docker image (optional)
```bash
mvn -DskipTests package
java -jar target/grocery-app-simple-0.0.1-SNAPSHOT.jar
```

## Extend Ideas
- Add `OrderItem` entity to store snapshot of cart items
- Add user auth (JWT/Firebase)
- Add pagination & search on products
- Move to MySQL/PostgreSQL by changing `application.properties`
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/grocery
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```
