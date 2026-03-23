# E-Commerce Microservices Application

A complete microservice-based e-commerce application demonstrating real-world architecture patterns with Spring Boot and Docker.

## Overview

This project demonstrates a scalable e-commerce platform with the following microservices:

- **API Gateway** (Port 8000) - Routes requests to appropriate microservices
- **User Service** (Port 8001) - Manages user accounts and profiles
- **Order Service** (Port 8002) - Handles order creation and management
- **Notification Service** (Port 8003) - Sends email and shipment notifications

Each service has its own database, allowing true service independence and scalability.

## Architecture

```
┌─────────────────┐
│   Client/User   │
└────────┬────────┘
         │
         ▼
┌─────────────────────────────┐
│     API Gateway (8000)      │
│  Spring Cloud Gateway       │
└──┬────────────┬────────┬────┘
   │            │        │
   ▼            ▼        ▼
┌──────┐   ┌──────┐   ┌────────────┐
│User  │   │Order │   │Notification│
│Svc   │   │Svc   │   │ Service    │
│8001  │   │8002  │   │ 8003       │
└──┬───┘   └──┬───┘   └────────────┘
   │          │
   ▼          ▼
┌──────┐   ┌──────┐
│User  │   │Order │
│MySQL │   │MySQL │
└──────┘   └──────┘
```

## Services

### 1. User Service (Port 8001)
Manages user accounts and profiles.

**Database:** MySQL (user-db:3308)

**Endpoints:**
- `POST /api/users` - Create new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user
- `GET /api/users/count` - Get total users count
- `GET /api/users/health` - Health check

**Entity Fields:**
- id, username, email, fullName, phone, address

### 2. Order Service (Port 8002)
Manages orders and integrates with User Service.

**Database:** MySQL (order-db:3309)

**Endpoints:**
- `POST /api/orders` - Create new order
- `GET /api/orders` - Get all orders
- `GET /api/orders/{id}` - Get order by ID
- `GET /api/orders/user/{userId}` - Get orders by user
- `GET /api/orders/status/{status}` - Get orders by status
- `PUT /api/orders/{id}` - Update order
- `DELETE /api/orders/{id}` - Delete order
- `GET /api/orders/count` - Get total orders count
- `GET /api/orders/health` - Health check

**Entity Fields:**
- id, userId, productName, quantity, price, status

**Service Integration:**
- Calls User Service to verify user exists before creating order

### 3. Notification Service (Port 8003)
Sends email and shipment notifications.

**Endpoints:**
- `POST /api/notifications/send-order-confirmation` - Send order confirmation
- `POST /api/notifications/send-shipment-notification` - Send shipment update
- `GET /api/notifications/health` - Health check

### 4. API Gateway (Port 8000)
Routes all incoming requests to appropriate microservices.

**Routing Rules:**
- `/api/users/**` → User Service (8001)
- `/api/orders/**` → Order Service (8002)
- `/api/notifications/**` → Notification Service (8003)

## Getting Started

### Prerequisites
- Docker
- Docker Compose
- Java 17+ (for local development)

### Running with Docker Compose

1. **Navigate to the project root:**
   ```bash
   cd microservices-ecommerce
   ```

2. **Build and start all services:**
   ```bash
   docker compose up --build
   ```

3. **Wait for all services to start** (approximately 30-60 seconds)

### Verifying Services

Check if all services are running:
```bash
docker compose ps
```

### Testing the Application

Access services through the API Gateway at `http://localhost:8000`

#### 1. Create a User
```bash
curl -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "johndoe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "phone": "1234567890",
    "address": "123 Main St, City"
  }'
```

#### 2. Get All Users
```bash
curl http://localhost:8000/api/users
```

#### 3. Create an Order
```bash
curl -X POST http://localhost:8000/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productName": "Laptop",
    "quantity": 1,
    "price": 1299.99
  }'
```

#### 4. Get All Orders
```bash
curl http://localhost:8000/api/orders
```

#### 5. Get Orders by User
```bash
curl http://localhost:8000/api/orders/user/1
```

#### 6. Send Order Confirmation
```bash
curl -X POST "http://localhost:8000/api/notifications/send-order-confirmation?orderId=1&userId=1&productName=Laptop&quantity=1&totalPrice=1299.99"
```

#### 7. Health Checks
```bash
curl http://localhost:8000/api/users/health
curl http://localhost:8000/api/orders/health
curl http://localhost:8000/api/notifications/health
```

## Project Structure

```
microservices-ecommerce/
├── user-service/
│   ├── src/main/java/com/ecommerce/user/
│   │   ├── entity/
│   │   ├── repository/
│   │   ├── service/
│   │   └── controller/
│   ├── pom.xml
│   └── Dockerfile
├── order-service/
│   ├── src/main/java/com/ecommerce/order/
│   │   ├── entity/
│   │   ├── repository/
│   │   ├── service/
│   │   └── controller/
│   ├── pom.xml
│   └── Dockerfile
├── notification-service/
│   ├── src/main/java/com/ecommerce/notification/
│   │   └── controller/
│   ├── pom.xml
│   └── Dockerfile
├── api-gateway/
│   ├── src/main/java/com/ecommerce/gateway/
│   ├── pom.xml
│   └── Dockerfile
├── docker-compose.yml
└── README.md
```

## Key Technologies

- **Spring Boot 3.2.0** - Microservice framework
- **Spring Cloud Gateway** - API Gateway
- **Spring Data JPA** - ORM
- **MySQL 8.0** - Relational database
- **Docker & Docker Compose** - Containerization and orchestration
- **Java 17** - Programming language

## Docker Details

### Multi-Stage Dockerfile
Each service uses a multi-stage Dockerfile for efficiency:
1. **Build Stage** - Compiles the Maven project
2. **Runtime Stage** - Uses lightweight JRE image

This approach reduces final image size from ~300MB to ~150MB per service.

### Docker Compose
- Creates isolated network (`ecommerce-network`) for inter-service communication
- Each service has its own database container
- Data persists using named volumes (`user_data`, `order_data`)
- Services automatically restart on failure
- Dependency management ensures correct startup order

## Stopping Services

```bash
docker compose down
```

To also remove volumes:
```bash
docker compose down -v
```

## View Logs

View logs for all services:
```bash
docker compose logs -f
```

View logs for a specific service:
```bash
docker compose logs -f user-service
```

## Design Patterns

### 1. **Microservices Pattern**
   - Independent deployable services
   - Service-specific databases
   - Inter-service communication via REST

### 2. **API Gateway Pattern**
   - Single entry point for all client requests
   - Request routing to appropriate services
   - Centralized configuration

### 3. **Database per Service**
   - User Service - user_db
   - Order Service - orders_db
   - Data isolation and independence

### 4. **Service-to-Service Communication**
   - Order Service calls User Service via RestTemplate
   - HTTP-based synchronous communication

## Scalability Improvements

The following can be added for production:

1. **Service Discovery** - Consul, Eureka
2. **Load Balancing** - Nginx, HAProxy
3. **Message Queue** - RabbitMQ, Kafka for async communication
4. **Circuit Breaker** - Hystrix, Resilience4j
5. **Distributed Tracing** - ELK Stack, Jaeger
6. **Monitoring & Alerting** - Prometheus, Grafana
7. **Kubernetes Orchestration** - For auto-scaling and self-healing

## Future Enhancements

- [ ] Add authentication & authorization (JWT)
- [ ] Implement Resilience4j for circuit breaking
- [ ] Add Kafka for async order processing
- [ ] Deploy to Kubernetes
- [ ] Add comprehensive logging with ELK stack
- [ ] Implement distributed tracing with Jaeger
- [ ] Add API documentation with Swagger/OpenAPI

## Troubleshooting

### Port Already in Use
```bash
lsof -i :8000  # Find process using port 8000
kill -9 <PID>  # Kill the process
```

### Service Connection Issues
- Ensure all services are running: `docker compose ps`
- Check service logs: `docker compose logs service-name`
- Verify network: `docker network ls`

### Database Connection Errors
- Check database container is healthy
- Verify connection strings in application.properties
- Check MySQL credentials

## License

This project is open source and available under the MIT License.

## Author

Created as a demonstration of microservice architecture with Spring Boot and Docker.
