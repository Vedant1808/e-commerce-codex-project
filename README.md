# E-Commerce Full-Stack Application

Production-ready full-stack e-commerce starter built with **Spring Boot + React**.

## Tech Stack
- Frontend: React, React Router, Axios, Context API, modular CSS
- Backend: Spring Boot, Spring Security, JWT, JPA/Hibernate, Validation, DTO pattern
- Database: MySQL
- Build/Tools: Maven, npm, Postman, Git

## Project Structure

```text
backend/
  src/main/java/com/ecommerce
    controller service serviceImpl repository entity dto security config exception util
frontend/
  src/components src/pages src/services src/hooks src/context src/utils src/assets
```

## Features
- JWT authentication (register/login/logout)
- Role-based authorization (USER, ADMIN)
- Product catalog with search/filter/sort/pagination
- Cart management APIs and UI
- Order placement and order history
- Admin APIs for product/order/user management
- Reviews and ratings, wishlist, coupons (initial implementation hooks)
- Global exception handling and validation
- Responsive UI with reusable components

## Run Backend
```bash
cd backend
cp .env.example .env
mvn spring-boot:run
```

## Run Frontend
```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```

## Environment Variables
### Backend (`backend/.env.example`)
- `DB_URL=jdbc:mysql://localhost:3306/ecommerce`
- `DB_USER=root`
- `DB_PASSWORD=password`
- `JWT_SECRET=change-me`
- `JWT_EXPIRATION_MS=86400000`

### Frontend (`frontend/.env.example`)
- `VITE_API_BASE_URL=http://localhost:8080/api`

## API Documentation
See `docs/api.md` for endpoint details and request/response examples.

## Database Schema
See `docs/schema.sql` for MySQL schema.

## Deployment Notes
- Backend: `mvn clean package`, run generated jar.
- Frontend: `npm run build`, serve `dist/` via Nginx/CDN.
- Optional Docker support included via root-level `docker-compose.yml`.
