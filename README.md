# User Management CRUD Application

A full-stack CRUD application for managing users and their notes, built with Angular 21 frontend and Spring Boot 4 backend.

## Architecture Overview

### Backend Structure
- **Controller Layer**: REST endpoints in `UserController`
- **Service Layer**: Business logic in `UserService`
- **Repository Layer**: Data access with Spring Data JPA in `UserRepository`
- **Entity + DTO**: `User` entity and `UserDTO` for API communication
- **Exception Handling**: Global exception handler for validation and errors

### Frontend Structure
- **Components**: `UserListComponent` for displaying users, `UserFormComponent` for create/edit
- **Service Layer**: `UserService` for API communication
- **Models**: `User` interface for type safety
- **Routing**: Basic routing for list, create, and edit views

### Data Flow
1. Frontend makes HTTP requests to backend API
2. Backend validates input with DTOs
3. Service layer handles business logic
4. Repository layer interacts with H2 database
5. Responses flow back through the layers

## Tech Decisions

### Why Angular and Spring Boot?
- **Angular**: Modern, component-based framework with strong TypeScript support, reactive forms for validation, and excellent tooling
- **Spring Boot**: Rapid development with auto-configuration, JPA for ORM, and built-in validation
- **H2**: Lightweight embedded database perfect for development and demos

### Tradeoffs Made
- Used embedded H2 for simplicity; in production, would use PostgreSQL/MySQL
- Kept frontend simple with basic styling; could add Material UI or Bootstrap
- Focused on core CRUD without advanced features like pagination or search

## How to Run Locally

### Prerequisites
- Java 25
- Node.js 18+
- npm or yarn

### Backend Setup
1. Navigate to `backend` directory
2. Run `mvn spring-boot:run`
3. Backend will start on `http://localhost:8080`

### Frontend Setup
1. Navigate to `frontend` directory
2. Run `npm install`
3. Run `npm start`
4. Frontend will start on `http://localhost:4200`

### Access the Application
- Open `http://localhost:4200` in your browser
- The app will connect to the backend API automatically

## API Endpoints

- `GET /api/users` - List all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

## Improvements (if more time)

### Authentication
- Add JWT-based authentication
- Implement user roles and permissions

### Pagination
- Add pagination for large user lists
- Implement server-side sorting and filtering

### Testing
- Unit tests for services and components
- Integration tests for API endpoints
- E2E tests with Cypress

### Deployment
- Dockerize the application
- Set up CI/CD pipeline
- Deploy to cloud platform (AWS, Heroku, etc.)

### Additional Features
- Search and filter users
- Export users to CSV
- User profile pictures
- Audit logging for changes