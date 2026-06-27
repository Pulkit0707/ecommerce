# E-Commerce Application

A Spring Boot-based e-commerce REST API with role-based access control, supporting buyers and sellers with distinct functionalities.

## Features

### User Management
- **Role-based authentication** (Buyer, Seller, Admin)
- Secure password encryption using BCrypt
- Custom UserDetailsService for authentication
- Multiple login options (username, email, phone)

### Shopping Cart (Buyer Only)
- Automatic cart creation on buyer registration
- Add/remove items from cart
- Update item quantities
- Real-time price calculation
- Cart automatically deleted with user account

### Product Management (Seller Only)
- Sellers can create, update, and delete their products
- Product listing for all users

### Security
- Spring Security with method-level authorization
- Role-based endpoint protection
- JWT-ready architecture

## Tech Stack

- **Framework**: Spring Boot 4.1.0
- **Security**: Spring Security with BCrypt
- **Database**: JPA/Hibernate
- **Build Tool**: Maven
- **Java Version**: 17

## Project Structure

```
src/main/java/com/example/ecommerce/
├── config/
│   └── SpringSecurity.java          # Security configuration
├── controller/
│   ├── CartController.java          # Cart endpoints (Buyer only)
│   ├── ProductController.java       # Product endpoints
│   └── UserController.java          # User management
├── entity/
│   ├── User.java                    # User entity with role
│   ├── Role.java                    # Enum (BUYER, SELLER, ADMIN)
│   ├── Product.java                 # Product entity
│   ├── Cart.java                    # Shopping cart
│   └── CartItem.java                # Individual cart items
├── repository/
│   ├── UserRepository.java
│   ├── ProductRepository.java
│   └── CartRepository.java
└── service/
    ├── UserService.java
    ├── ProductService.java
    ├── CartService.java
    └── CustomUserDetailsService.java
```

## API Endpoints

### Authentication
```
POST /api/auth/register    # Register new user
POST /api/auth/login       # User login
```

### Cart Management (Buyer Only)
```
GET    /api/cart                      # Get current user's cart
POST   /api/cart/items                # Add item to cart
        ?productId={id}&quantity={qty}
PUT    /api/cart/items/{itemId}      # Update item quantity
        ?quantity={qty}
DELETE /api/cart/items/{itemId}      # Remove item from cart
DELETE /api/cart/clear                # Clear entire cart
```

### Product Management
```
GET    /api/products              # List all products (Public)
POST   /api/seller/products       # Create product (Seller only)
PUT    /api/seller/products/{id}  # Update product (Seller only)
DELETE /api/seller/products/{id}  # Delete product (Seller only)
```

## Database Schema

### Users
- id (PK)
- name
- email (unique)
- password (encrypted)
- phone (unique)
- role (BUYER/SELLER/ADMIN)

### Products
- id (PK)
- name
- description
- price
- stock
- user_id (FK) - seller who created the product

### Carts
- id (PK)
- user_id (FK) - one-to-one with User
- created_at
- updated_at

### Cart Items
- id (PK)
- cart_id (FK)
- product_id (FK)
- quantity
- price_at_add - snapshot of price when added
- added_at

## Key Features Explained

### Automatic Cart Management
- Cart is automatically created when a **BUYER** registers
- Cart is automatically deleted when user account is deleted (cascade)
- Total price is calculated dynamically: `sum(quantity × priceAtAdd)`

### Role-Based Access Control
- **BUYER**: Can browse products, manage cart, place orders
- **SELLER**: Can manage their own products, view orders
- **ADMIN**: Full system access

### Security Configuration
- Password encoding: BCrypt
- Cart endpoints: `ROLE_BUYER` only
- Seller product management: `ROLE_SELLER` only
- Public endpoints: `/api/auth/**`

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Database (MySQL/PostgreSQL/H2)

### Configuration

1. Configure database in `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

2. Build the project:
```bash
./mvnw clean install
```

3. Run the application:
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## Development

### Adding New Features
- Controllers: Place in `controller/` package
- Add `@PreAuthorize("hasRole('ROLE_NAME')")` for authorization
- Services should handle business logic
- Repositories for database operations

### Testing
```bash
./mvnw test
```

## Future Enhancements
- [ ] Order management system
- [ ] Payment integration
- [ ] Product reviews and ratings
- [ ] Wishlist functionality
- [ ] Admin dashboard
- [ ] Email notifications
- [ ] Product search and filters
- [ ] Image upload for products

## License
This project is open source and available under the MIT License.

## Contributors
- Pulkit Chawla
- Built with assistance from Claude Sonnet 4.5
