# Task Management Platform

A highly scalable, production-grade full-stack web application built using Java 21, Spring Boot 3, and React.js.

## Tech Stack

### Backend
- Java 21 & Spring Boot 3
- Spring Security with JWT Authentication
- Spring Data JPA & Hibernate
- MySQL Database
- MapStruct for DTO mapping
- Global Exception Handling & Jakarta Validation
- Swagger OpenAPI Documentation
- Docker Containerization

### Frontend
- React.js with Vite & TypeScript
- Tailwind CSS for modern styling
- Axios for API communication
- React Router DOM for routing
- Context API for Auth State Management
- Lucide React Icons
- Sonner for Toast Notifications

## Prerequisites
- Docker and Docker Compose
- Node.js 20+ (for local frontend development)
- Maven 3.9+ (for local backend development)
- Java 21 (for local backend development)

## Running the Application (Docker)

The easiest way to run the entire application stack (MySQL, Backend, Frontend) is using Docker Compose.

1. Clone the repository
2. Navigate to the project root: `cd Primetrade`
3. Run the following command:
   ```bash
   docker-compose up --build -d
   ```
4. The application will be accessible at:
   - Frontend: http://localhost:80
   - Backend API: http://localhost:8080/api/
   - Swagger UI: http://localhost:8080/swagger-ui/index.html

## Local Development Setup

### Backend
1. Navigate to the `backend` directory: `cd backend`
2. Ensure you have a running MySQL instance (or start just the db service from compose).
3. Build the project: `mvn clean install`
4. Run the application: `mvn spring-boot:run`

### Frontend
1. Navigate to the `frontend` directory: `cd frontend`
2. Install dependencies: `npm install`
3. Start the dev server: `npm run dev`
4. The frontend will be available at http://localhost:5173

## Features

- **User Authentication**: Secure JWT-based login and registration.
- **Role-based Access Control**: Distinguish between `ROLE_USER` and `ROLE_ADMIN`.
- **Task Management**: Create, read, update, and delete tasks.
- **Task Organization**: Track priorities (Low, Medium, High) and statuses (Pending, In Progress, Completed).
- **Admin Dashboard**: View registered users and monitor system statistics.
- **Modern UI**: Dark mode dashboard with glassmorphism design and responsive layout.

## Environment Variables

### Backend (`application.properties`)
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `JWT_SECRET` (Use a strong base64 encoded string)
- `JWT_EXPIRATION_MS`

### Frontend (`.env`)
- `VITE_API_BASE_URL` (Defaults to `http://localhost:8080/api`)
