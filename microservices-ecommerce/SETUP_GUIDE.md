# Microservices E-Commerce Application - Complete Setup Guide

## 🚀 Quick Start

### Step 1: Navigate to Project
```bash
cd /Users/shwetapatil/Documents/Courses_InterviewPrep/Docker/microservices-ecommerce
```

### Step 2: Start All Services
```bash
docker compose up --build
```

### Step 3: Wait for Services to Start
- User Service: ~20-30 seconds
- Order Service: ~20-30 seconds
- Notification Service: ~10-15 seconds
- API Gateway: ~10-15 seconds

### Step 4: Verify Services
```bash
docker compose ps
```

Expected output:
```
NAME                 IMAGE                           STATUS
api-gateway          api-gateway:latest             Up 5 seconds
order-db             mysql:8.0                       Up 10 seconds
order-service        order-service:latest           Up 5 seconds
user-db              mysql:8.0                       Up 10 seconds
user-service         user-service:latest            Up 5 seconds
notification-service notification-service:latest    Up 3 seconds
```

## 📋 Service Endpoints

All services are accessible through the **API Gateway** at `http://localhost:8000`

### User Service (`/api/users`)
```bash
# Create user
curl -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "email": "john@example.com",
    "fullName": "John Doe",
    "phone": "9876543210",
    "address": "123 Main Street, New York"
  }'

# Get all users
curl http://localhost:8000/api/users

# Get specific user
curl http://localhost:8000/api/users/1

# Update user
curl -X PUT http://localhost:8000/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe_updated",
    "email": "newemail@example.com",
    "fullName": "John Updated",
    "phone": "1234567890",
    "address": "456 Oak Street"
  }'

# Delete user
curl -X DELETE http://localhost:8000/api/users/1

# Get user count
curl http://localhost:8000/api/users/count

# Health check
curl http://localhost:8000/api/users/health
```

### Order Service (`/api/orders`)
```bash
# Create order (requires valid userId)
curl -X POST http://localhost:8000/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productName": "Wireless Headphones",
    "quantity": 2,
    "price": 79.99
  }'

# Get all orders
curl http://localhost:8000/api/orders

# Get specific order
curl http://localhost:8000/api/orders/1

# Get orders by user
curl http://localhost:8000/api/orders/user/1

# Get orders by status
curl http://localhost:8000/api/orders/status/PENDING

# Update order
curl -X PUT http://localhost:8000/api/orders/1 \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productName": "Updated Product",
    "quantity": 3,
    "price": 99.99,
    "status": "CONFIRMED"
  }'

# Delete order
curl -X DELETE http://localhost:8000/api/orders/1

# Get order count
curl http://localhost:8000/api/orders/count

# Health check
curl http://localhost:8000/api/orders/health
```

### Notification Service (`/api/notifications`)
```bash
# Send order confirmation
curl -X POST "http://localhost:8000/api/notifications/send-order-confirmation?orderId=1&userId=1&productName=Headphones&quantity=2&totalPrice=159.98"

# Send shipment notification
curl -X POST "http://localhost:8000/api/notifications/send-shipment-notification?orderId=1&trackingNumber=TRK123456789"

# Health check
curl http://localhost:8000/api/notifications/health
```

## 🔍 View Service Logs

```bash
# View all service logs
docker compose logs -f

# View specific service logs
docker compose logs -f user-service
docker compose logs -f order-service
docker compose logs -f notification-service
docker compose logs -f api-gateway

# View database logs
docker compose logs -f user-db
docker compose logs -f order-db
```

## 🛑 Stop Services

```bash
# Stop all services (keep data)
docker compose down

# Stop and remove volumes (delete all data)
docker compose down -v
```

## 📊 Database Access

### User Service Database
- **Container:** user-db
- **Port:** 3308
- **Database:** users_db
- **Username:** root
- **Password:** rootpassword

Connection:
```bash
mysql -h 127.0.0.1 -P 3308 -u root -prootpassword users_db
```

### Order Service Database
- **Container:** order-db
- **Port:** 3309
- **Database:** orders_db
- **Username:** root
- **Password:** rootpassword

Connection:
```bash
mysql -h 127.0.0.1 -P 3309 -u root -prootpassword orders_db
```

## 📝 Complete Testing Workflow

### 1. Create a User
```bash
curl -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "alice_smith",
    "email": "alice@example.com",
    "fullName": "Alice Smith",
    "phone": "5551234567",
    "address": "789 Elm Street, Boston"
  }'
```
Save the returned user ID (e.g., 1)

### 2. Create Another User
```bash
curl -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "username": "bob_jones",
    "email": "bob@example.com",
    "fullName": "Bob Jones",
    "phone": "5559876543",
    "address": "321 Pine Street, Seattle"
  }'
```

### 3. Verify Users Created
```bash
curl http://localhost:8000/api/users
```

### 4. Create Order for User 1
```bash
curl -X POST http://localhost:8000/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productName": "MacBook Pro",
    "quantity": 1,
    "price": 1299.99
  }'
```
Save the returned order ID (e.g., 1)

### 5. Create Another Order
```bash
curl -X POST http://localhost:8000/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productName": "iPhone 15",
    "quantity": 2,
    "price": 999.99
  }'
```

### 6. Verify Orders Created
```bash
curl http://localhost:8000/api/orders
```

### 7. Get Orders by User
```bash
curl http://localhost:8000/api/orders/user/1
```

### 8: Send Order Confirmation Notification
```bash
curl -X POST "http://localhost:8000/api/notifications/send-order-confirmation?orderId=1&userId=1&productName=MacBook%20Pro&quantity=1&totalPrice=1299.99"
```

### 9. Update Order Status
```bash
curl -X PUT http://localhost:8000/api/orders/1 \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "productName": "MacBook Pro",
    "quantity": 1,
    "price": 1299.99,
    "status": "SHIPPED"
  }'
```

### 10. Send Shipment Notification
```bash
curl -X POST "http://localhost:8000/api/notifications/send-shipment-notification?orderId=1&trackingNumber=TRACK001122334"
```

## 🐳 Docker Commands

```bash
# List all running containers
docker ps

# Build all services
docker compose build

# Start services in background
docker compose up -d

# Stop all services
docker compose stop

# Restart specific service
docker compose restart user-service

# Remove all containers and networks
docker compose down

# Check resource usage
docker stats

# Exec into container
docker exec -it user-service bash

# View container logs
docker logs -f user-service
```

## 📈 Performance Monitoring

```bash
# View real-time resource usage of all containers
docker stats

# Check network connectivity
docker network inspect microservices-ecommerce_ecommerce-network

# Verify all services are connected
docker compose ps --services
```

## 🔧 Troubleshooting

### Issue: Port Already in Use
```bash
# Find process using port 8000
lsof -i :8000

# Kill process
kill -9 <PID>

# Or use different port in docker-compose.yml
```

### Issue: Database Connection Error
```bash
# Check database container status
docker compose logs user-db

# Verify database is healthy
docker exec user-db mysql -u root -prootpassword -e "SELECT 1"
```

### Issue: Service Not Responding
```bash
# Check service logs
docker compose logs user-service

# Restart service
docker compose restart user-service

# Verify network connectivity
docker network inspect microservices-ecommerce_ecommerce-network
```

### Issue: Images Not Found
```bash
# Force rebuild all images
docker compose build --no-cache

# Then start services
docker compose up
```

## 📚 Architecture Diagram

```
┌─────────────────────────────────────────────────────┐
│                  Client Applications                  │
└────────────────────┬────────────────────────────────┘
                     │
                     ▼
        ┌────────────────────────────┐
        │    API Gateway (8000)       │
        │  Spring Cloud Gateway       │
        │  Routes: /api/users/...     │
        │         /api/orders/...     │
        │         /api/notifications..│
        └────┬──────────┬──────────┬──┘
             │          │          │
             ▼          ▼          ▼
    ┌──────────────┐ ┌──────────────┐ ┌────────────────┐
    │ User Service │ │Order Service │ │Notification    │
    │   (8001)     │ │  (8002)      │ │Service (8003)  │
    │              │ │              │ │                │
    │ ┌──────────┐ │ │ ┌──────────┐ │ │ (No Database)  │
    │ │User Entity│ │ │ │Order Ent.│ │ │                │
    │ │Repository │ │ │ │Repo      │ │ │ Sends emails & │
    │ │Service    │ │ │ │Service   │ │ │ notifications  │
    │ └──────────┘ │ │ └──────────┘ │ └────────────────┘
    │              │ │              │
    │  Calls       │ │ Calls User   │
    │  RestTemplate│ │  Service     │
    └──────┬───────┘ └──────┬───────┘
           │                │
           ▼                ▼
    ┌──────────────┐ ┌──────────────┐
    │   User DB    │ │  Order DB    │
    │  MySQL 8.0   │ │ MySQL 8.0    │
    │(3308)        │ │ (3309)       │
    └──────────────┘ └──────────────┘
```

## 🎯 Real-World Scenario

This application simulates an e-commerce platform where:

1. **Users** register/manage their profiles
2. **Orders** are placed by users
3. **Order Service** validates orders by checking user existence
4. **Notifications** are sent automatically when orders are created or shipped
5. **API Gateway** provides a single entry point for all operations

## 🚀 Production Considerations

For production deployment, consider:

1. **Service Discovery** - Eureka, Consul
2. **Load Balancing** - Nginx, HAProxy
3. **Message Queue** - RabbitMQ, Kafka
4. **Circuit Breaker** - Resilience4j, Hystrix
5. **Authentication** - Spring Security, OAuth2, JWT
6. **Distributed Tracing** - Jaeger, Zipkin
7. **Monitoring** - Prometheus, Grafana
8. **Logging** - ELK Stack, Loki
9. **Container Orchestration** - Kubernetes
10. **API Documentation** - Swagger/OpenAPI

## 📞 Support

For issues or questions, refer to the main README.md file in this directory.

---

**Happy Testing! 🎉**
