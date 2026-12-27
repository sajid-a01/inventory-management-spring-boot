# Inventory Management System

A REST API built using Java and Spring Boot to manage products, categories, suppliers, and stock movements.

## Technology Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- JUnit & Mockito

## Features

- Product CRUD operations
- Category management
- Supplier management
- Stock addition and removal
- Stock movement history
- Product search
- Pagination and sorting
- Low-stock alerts
- Validation and exception handling

## Project Structure

```text
inventory-management/
├── src/
├── postman/
├── pom.xml
└── README.md
```

## Database Setup

Create a MySQL database named `inventory_db`.

Configure your database connection in `application.properties`.

## Run the Application

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Application URL:

http://localhost:8080

## API Endpoints

| Method | Endpoint |
|---|---|
| POST | /api/products |
| GET | /api/products |
| PUT | /api/products/{id} |
| DELETE | /api/products/{id} |
| POST | /api/categories |
| GET | /api/categories |
| POST | /api/suppliers |
| GET | /api/suppliers |
| POST | /api/stock/add/{id} |
| POST | /api/stock/remove/{id} |
| GET | /api/stock/history/{id} |

## Run Unit Tests

```powershell
.\mvnw.cmd test
```

## Postman

The Postman collection and environment are stored in the `postman` folder.

## Example Product

```json
{
  "name": "Laptop",
  "price": 65000,
  "quantity": 10
}
```