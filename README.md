# Payment Service

The Payment Service processes insurance claim payments for approved claims and provides comprehensive payment tracking and management.

## Features

- Process payments for approved claims with automatic reference generation
- Comprehensive payment status tracking (INITIATED → PROCESSING → PAID/FAILED)
- Payment retrieval by ID, reference, or claim number
- Status updates for payment processing
- Audit trail with created/updated timestamps
- Global exception handling with structured error responses
- OpenAPI/Swagger documentation
- Health check endpoints
- PostgreSQL database with Flyway migrations

## Technology Stack

- **Java**: 26
- **Spring Boot**: 3.3.3
- **Database**: PostgreSQL (Neon cloud or local)
- **ORM**: Spring Data JPA with Hibernate
- **Migration**: Flyway
- **API Docs**: OpenAPI 3.0 with Swagger UI
- **Testing**: JUnit 5, Mockito, Testcontainers
- **Container**: Docker with multi-stage builds

## Prerequisites

- Java 26
- Maven 3.9+
- PostgreSQL (local or Neon cloud)

## Local Development Setup

### 1. Database Setup

**Option A: Local PostgreSQL**

```bash
# Using Docker
docker run --name postgres -e POSTGRES_PASSWORD=postgres -p 5432:5432 -d postgres:15-alpine

# Create database
docker exec -it postgres createdb -U postgres payment_service_db
```

**Option B: Neon PostgreSQL (Cloud)**

- Create account at [neon.tech](https://neon.tech)
- Create a project and database
- Copy the connection string

### 2. Environment Configuration

Create `.env` file in the root directory:

```bash
# For local development
NEON_DATABASE_URL=jdbc:postgresql://localhost:5432/payment_service_db

# For Neon cloud (replace with your actual connection string)
# NEON_DATABASE_URL=postgresql://username:password@hostname/database?sslmode=require
```

### 3. Build and Run

```bash
# Build the application
mvn clean package

# Run with local profile
java -jar target/payment-service-0.0.1-SNAPSHOT.jar --spring.profiles.active=local

# Or run with Neon
java -jar target/payment-service-0.0.1-SNAPSHOT.jar
```

## API Endpoints

### Process Payment

```http
POST /api/payments/process
Content-Type: application/json

{
  "claimNumber": "CLAIM-12345",
  "amount": 1500.00,
  "remarks": "Settlement payment for accident claim"
}
```

**Response:**

```json
{
  "id": 1,
  "paymentReference": "PAY-A1B2C3D4",
  "claimNumber": "CLAIM-12345",
  "amount": 1500.0,
  "paymentStatus": "PAID",
  "paymentDate": "2024-01-15T10:30:00Z",
  "remarks": "Settlement payment for accident claim",
  "createdAt": "2024-01-15T10:30:00Z",
  "updatedAt": "2024-01-15T10:30:00Z"
}
```

### Get Payment by ID

```http
GET /api/payments/{id}
```

### Get Payment by Reference

```http
GET /api/payments/reference/{paymentReference}
```

### Get Payments by Claim Number

```http
GET /api/payments/claim/{claimNumber}
```

### List All Payments

```http
GET /api/payments
```

### Update Payment Status

```http
PATCH /api/payments/{id}/status
Content-Type: application/json

{
  "status": "FAILED"
}
```

## Business Logic

### Payment Processing Flow

1. **INITIATED**: Payment request received
2. **PROCESSING**: Payment being processed (simulated)
3. **PAID**: Payment successfully completed
4. **FAILED**: Payment processing failed

### Payment Reference Generation

- Format: `PAY-XXXXXXXX` (8-character UUID)
- Unique across all payments
- Automatically generated on payment creation

### Idempotency

- Same claim number can have multiple payments
- Each payment gets unique reference and ID
- No duplicate prevention (business logic can be added if needed)

## Docker Deployment

### Build Image

```bash
docker build -t payment-service .
```

### Run with Local PostgreSQL

```bash
docker run --rm -p 8083:8083 \
  -e SPRING_PROFILES_ACTIVE=local \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=5432 \
  -e DB_NAME=payment_service_db \
  -e DB_USERNAME=postgres \
  -e DB_PASSWORD=postgres \
  payment-service
```

### Run with Neon PostgreSQL

```bash
docker run --rm -p 8083:8083 \
  -e NEON_DATABASE_URL="your_neon_connection_string" \
  payment-service
```

## Docker Compose (with other services)

See root `docker-compose.yml` and `docker-compose-neon.yml` for complete setup.

## Testing

### Unit Tests

```bash
mvn test
```

### Integration Tests

```bash
mvn verify
```

### Test Coverage

- Controller layer tests with MockMvc
- Service layer tests with Mockito
- Entity and DTO mapping tests

## API Documentation

### Swagger UI

- **Local**: http://localhost:8083/swagger-ui.html
- **Docker**: http://localhost:8083/swagger-ui.html

### OpenAPI Spec

- **JSON**: http://localhost:8083/v3/api-docs
- **YAML**: http://localhost:8083/v3/api-docs.yaml

## Health Checks

### Application Health

```http
GET /actuator/health
```

### Database Health

```http
GET /actuator/health/db
```

### Metrics

```http
GET /actuator/prometheus
```

## Configuration

### Application Profiles

- **default**: Uses `NEON_DATABASE_URL` environment variable
- **local**: Uses local PostgreSQL with explicit credentials

### Environment Variables

- `NEON_DATABASE_URL`: Full PostgreSQL connection string
- `SPRING_PROFILES_ACTIVE`: Application profile (default/local)

### Database Configuration

- **Pool Size**: 10 max, 2 min (configurable)
- **Timeout**: 30s connection timeout
- **Migrations**: Automatic with Flyway

## Monitoring & Logging

### Log Levels

- **Root**: INFO
- **Application**: DEBUG
- **Hibernate SQL**: Format enabled

### Health Endpoints

- `/actuator/health`: Overall health
- `/actuator/info`: Application info
- `/actuator/metrics`: Application metrics
- `/actuator/prometheus`: Prometheus metrics

## CI/CD

### GitHub Actions

- **Triggers**: Push/PR to `main` and `develop` branches
- **Java Version**: 26 (Eclipse Temurin)
- **Tests**: Unit and integration tests
- **Build**: Maven package

### Branch Strategy

- `main`: Production releases
- `develop`: Development and testing

## Error Handling

### Validation Errors

```json
{
  "validationErrors": {
    "claimNumber": "Claim number is required",
    "amount": "Amount is required"
  }
}
```

### Business Errors

```json
{
  "error": "Payment not found",
  "details": "Payment not found for id 123"
}
```

### System Errors

```json
{
  "error": "Unexpected error",
  "details": "Database connection failed"
}
```

## Database Schema

### Payments Table

```sql
CREATE TABLE payments (
  id BIGSERIAL PRIMARY KEY,
  payment_reference VARCHAR(64) NOT NULL UNIQUE,
  claim_number VARCHAR(128) NOT NULL,
  amount NUMERIC(19,2) NOT NULL,
  payment_status VARCHAR(32) NOT NULL,
  payment_date TIMESTAMP WITH TIME ZONE NOT NULL,
  remarks TEXT,
  created_at TIMESTAMP WITH TIME ZONE NOT NULL,
  updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);
```

## Contributing

1. Create feature branch from `develop`
2. Make changes with tests
3. Submit PR to `develop`
4. Merge to `main` for release

## License

This project is part of the HSBC Claim Management System.
