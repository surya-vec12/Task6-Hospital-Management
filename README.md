# Task 6 – CarePoint Hospital Management System (Capstone)

A learning/demo full-stack project with a Spring Boot REST API, MySQL persistence and React frontend.

## Backend setup
1. Install JDK 17, Maven and MySQL 8.
2. In `backend/src/main/resources/application.properties`, replace `CHANGE_ME` with your MySQL password.
3. Start MySQL.
4. In terminal: `cd backend` then `mvn spring-boot:run`.
5. Swagger UI: `http://localhost:8080/swagger-ui/index.html`.

## Frontend setup
1. Install Node.js 18+.
2. Open a second terminal: `cd frontend`
3. Run `npm install`
4. Run `npm run dev`
5. Open the Vite URL shown in terminal, usually `http://localhost:5173`.

## Features
- Patient create, list, update and delete.
- Doctor create and list.
- Appointment booking and status updates.
- Responsive React dashboard.
- MySQL persistence through Spring Data JPA/Hibernate.
- Swagger/OpenAPI dependency included.

## API endpoints
- GET/POST `/api/patients`; PUT/DELETE `/api/patients/{id}`
- GET/POST `/api/doctors`; DELETE `/api/doctors/{id}`
- GET/POST `/api/appointments`
- PUT `/api/appointments/{id}/status`

## Important security note
This capstone folder is an initial functional CRUD demo. The SecurityConfig currently permits API access to simplify local development. Before presenting it as a secure enterprise application, implement and test JWT registration/login, token validation, role-based authorization and secure CORS using the Task 5 implementation as a reference. Add a user/admin workflow and protect patient data. Do not use real patient records.

## Demo checklist
1. Start MySQL and backend.
2. Start frontend.
3. Add a doctor.
4. Add a patient.
5. Book a future appointment.
6. Change appointment status to COMPLETED or CANCELLED.
7. Capture screenshots and record a short walkthrough.
