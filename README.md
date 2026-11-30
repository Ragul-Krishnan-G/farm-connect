# FarmConnect – Livestock Management System

A training/demo full-stack application for managing livestock, farm inventory, resource requests, and feedback.

## Technology
- Backend: Java 17, Spring Boot 3.3, Spring Data JPA, Bean Validation
- Database: MySQL 8
- Frontend: Angular 17 standalone components
- API documentation: Springdoc OpenAPI
- Containerization: Docker and Docker Compose

## Features
- Create, view, update, and delete livestock records
- Manage farm inventory items
- Submit and track resource requests
- Submit and review feedback
- Centralized API error responses and request validation
- Health endpoint for basic application monitoring

> Training project: authentication is intentionally left as a clearly marked next implementation step. Do not claim JWT authentication is implemented until it is added and tested.

## Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 20+ and npm
- Angular CLI 17
- Docker Desktop (optional)

## Run with Docker
```bash
docker compose up --build
```
- Backend: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Frontend: http://localhost:4200
- MySQL: localhost:3306

## Run backend locally
```bash
cd backend
mvn spring-boot:run
```

## Run frontend locally
```bash
cd frontend
npm install
npm start
```

## Main API endpoints
| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/health` | Health check |
| GET/POST | `/api/livestock` | List/create livestock |
| GET/PUT/DELETE | `/api/livestock/{id}` | Read/update/delete livestock |
| GET/POST | `/api/inventory` | List/create inventory |
| GET/PUT/DELETE | `/api/inventory/{id}` | Read/update/delete inventory |
| GET/POST | `/api/requests` | List/create resource requests |
| PATCH | `/api/requests/{id}/status` | Update request status |
| GET/POST | `/api/feedback` | List/create feedback |

## Suggested next steps
1. Add JWT authentication and role-based authorization.
2. Add automated unit and integration tests.
3. Add structured logging and audit history.
4. Add CI with GitHub Actions.
5. Deploy backend and database to AWS using a managed database service.

## Disclaimer
This repository is a newly generated training-project starter. Review, run, test, and customize it before using it in a portfolio or describing its features as completed work.
