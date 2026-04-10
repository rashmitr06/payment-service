# Payment Service

The Payment Service processes approved claims and stores payment transaction details.

## Features

- Create payment for a claim
- List all payments
- Get payment by ID
- Get payments by claim number
- Provides payment reference generation and status tracking

## Local Run

1. Set database connection variables in `application.yml` or environment.
2. Build and run:
   ```bash
   mvn clean package
   java -jar target/payment-service-0.0.1-SNAPSHOT.jar
   ```

## API Endpoints

- `POST /api/payments`
- `GET /api/payments`
- `GET /api/payments/{id}`
- `GET /api/payments/by-claim/{claimNumber}`

## Swagger/OpenAPI

OpenAPI docs available at `/swagger-ui.html`.

## Docker

```bash
docker build -t payment-service ./payment-service
docker run --rm -p 8083:8083 \
  -e DB_HOST=postgres -e DB_PORT=5432 -e DB_NAME=insurance \
  -e DB_USERNAME=postgres -e DB_PASSWORD=postgres \
  payment-service
```

## CI

GitHub Actions workflow is configured in `.github/workflows/ci.yml`.
