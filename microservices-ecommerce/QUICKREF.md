# 🚀 Quick Reference Guide

## Directory Location
```
/Users/shwetapatil/Documents/Courses_InterviewPrep/Docker/microservices-ecommerce
```

## 📌 One-Liner Start
```bash
cd /Users/shwetapatil/Documents/Courses_InterviewPrep/Docker/microservices-ecommerce && docker compose up --build
```

## 🔗 API Gateway URL
```
http://localhost:8000
```

## 📋 All Endpoint Examples

### USERS
```bash
# Create
curl -X POST http://localhost:8000/api/users -H "Content-Type: application/json" -d '{"username":"user1","email":"user1@test.com","fullName":"User One","phone":"123456","address":"123 Street"}'

# Get all
curl http://localhost:8000/api/users

# Get by ID
curl http://localhost:8000/api/users/1

# Update
curl -X PUT http://localhost:8000/api/users/1 -H "Content-Type: application/json" -d '{"username":"user1","email":"new@test.com","fullName":"User One","phone":"123456","address":"456 Street"}'

# Delete
curl -X DELETE http://localhost:8000/api/users/1

# Count
curl http://localhost:8000/api/users/count

# Health
curl http://localhost:8000/api/users/health
```

### ORDERS
```bash
# Create (userId=1)
curl -X POST http://localhost:8000/api/orders -H "Content-Type: application/json" -d '{"userId":1,"productName":"Laptop","quantity":1,"price":999.99}'

# Get all
curl http://localhost:8000/api/orders

# Get by ID
curl http://localhost:8000/api/orders/1

# By user
curl http://localhost:8000/api/orders/user/1

# By status
curl http://localhost:8000/api/orders/status/PENDING

# Update
curl -X PUT http://localhost:8000/api/orders/1 -H "Content-Type: application/json" -d '{"userId":1,"productName":"Laptop","quantity":1,"price":999.99,"status":"SHIPPED"}'

# Delete
curl -X DELETE http://localhost:8000/api/orders/1

# Count
curl http://localhost:8000/api/orders/count

# Health
curl http://localhost:8000/api/orders/health
```

### NOTIFICATIONS
```bash
# Order confirmation
curl -X POST "http://localhost:8000/api/notifications/send-order-confirmation?orderId=1&userId=1&productName=Laptop&quantity=1&totalPrice=999.99"

# Shipment notification
curl -X POST "http://localhost:8000/api/notifications/send-shipment-notification?orderId=1&trackingNumber=TRK123"

# Health
curl http://localhost:8000/api/notifications/health
```

## 🐳 Docker Commands

```bash
# View running services
docker compose ps

# View logs (all)
docker compose logs -f

# View logs (specific)
docker compose logs -f user-service

# Stop services
docker compose down

# Stop and remove data
docker compose down -v

# Restart service
docker compose restart order-service

# Execute command in container
docker exec user-service ls -la

# Access database
docker exec -it user-db mysql -u root -prootpassword users_db
```

## 🔍 Service Ports

| Service | Port | Direct Access |
|---------|------|---------------|
| API Gateway | 8000 | http://localhost:8000 |
| User Service | 8001 | http://localhost:8001/api/users |
| Order Service | 8002 | http://localhost:8002/api/orders |
| Notification Service | 8003 | http://localhost:8003/api/notifications |
| User DB | 3308 | mysql://localhost:3308 |
| Order DB | 3309 | mysql://localhost:3309 |

## 📊 Database Details

### User DB
- Host: 127.0.0.1
- Port: 3308
- Database: users_db
- User: root
- Password: rootpassword

### Order DB
- Host: 127.0.0.1
- Port: 3309
- Database: orders_db
- User: root
- Password: rootpassword

## 📁 Important Files

| File | Purpose |
|------|---------|
| docker-compose.yml | Orchestration config |
| README.md | Full documentation |
| SETUP_GUIDE.md | Testing & setup guide |
| PROJECT_SUMMARY.md | Project overview |

## ⚡ Quick Testing Script

```bash
#!/bin/bash

echo "Creating user..."
USER_ID=$(curl -s -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{"username":"test_user","email":"test@example.com","fullName":"Test User","phone":"1234567890","address":"123 Test St"}' \
  | grep -o '"id":[0-9]*' | grep -o '[0-9]*')

echo "User created with ID: $USER_ID"

echo "Creating order..."
curl -X POST http://localhost:8000/api/orders \
  -H "Content-Type: application/json" \
  -d "{\"userId\":$USER_ID,\"productName\":\"Test Product\",\"quantity\":1,\"price\":99.99}"

echo "Sending notification..."
curl -X POST "http://localhost:8000/api/notifications/send-order-confirmation?orderId=1&userId=$USER_ID&productName=Test%20Product&quantity=1&totalPrice=99.99"

echo "Getting all users..."
curl http://localhost:8000/api/users

echo "Getting all orders..."
curl http://localhost:8000/api/orders
```

## 🆘 Troubleshooting

| Issue | Solution |
|-------|----------|
| Port in use | `lsof -i :8000` then `kill -9 <PID>` |
| DB connection error | Check `docker compose logs user-db` |
| Service not responding | Restart with `docker compose restart` |
| Build fails | Run `docker compose build --no-cache` |
| Can't connect to DB | Wait 30 seconds, services need time to start |

## 📝 Testing Checklist

- [ ] All services running (`docker compose ps`)
- [ ] Gateway responding (`curl http://localhost:8000/api/users/health`)
- [ ] User Service running
- [ ] Order Service running
- [ ] Notification Service running
- [ ] Can create users
- [ ] Can create orders
- [ ] Can send notifications
- [ ] Can query users by ID
- [ ] Can query orders by user

## 🎯 Architecture Summary

```
Clients (curl, Postman, etc.)
           ↓
    API Gateway (8000)
    ┌──────┴──────┬────────────┐
    ↓             ↓            ↓
User Service  Order Service  Notification
  (8001)        (8002)        (8003)
    ↓             ↓
  User DB      Order DB
  (3308)        (3309)
```

## 🔗 Direct Service Access (Bypass Gateway)

```bash
# User Service directly
curl http://localhost:8001/api/users

# Order Service directly
curl http://localhost:8002/api/orders

# Notification Service directly
curl http://localhost:8003/api/notifications/health
```

## 💾 Database SQL

### User Table
```sql
SELECT * FROM users;
INSERT INTO users VALUES (NULL, 'john', 'john@test.com', 'John Doe', '1234567890', '123 Main St');
```

### Order Table
```sql
SELECT * FROM orders;
INSERT INTO orders VALUES (NULL, 1, 'Laptop', 1, 999.99, 'PENDING');
```

## 📚 Documentation Files in Order

1. **README.md** - Complete project documentation
2. **SETUP_GUIDE.md** - Detailed setup and testing guide
3. **PROJECT_SUMMARY.md** - Project overview and architecture
4. **QUICKREF.md** - This file (quick reference)

## 🎓 Learning Path

```
Day 1: Setup & Run
  └─ Start services with docker compose up
  └─ Verify all services are running
  └─ Test basic endpoints

Day 2: User Operations
  └─ Create multiple users
  └─ Query users
  └─ Update and delete users

Day 3: Order Operations
  └─ Create orders for users
  └─ Test service-to-service communication
  └─ Query orders by various criteria

Day 4: Notifications & Advanced
  └─ Send notifications
  └─ Test error handling
  └─ Understand database persistence

Day 5: Docker & Deployment
  └─ Understand Docker architecture
  └─ Learn multi-stage builds
  └─ Study docker-compose orchestration
```

---

**Last Updated:** 23 March 2026  
**Status:** Production Ready ✅
