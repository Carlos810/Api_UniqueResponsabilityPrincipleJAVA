# Client & Phone Management API

## Overview
This project is a Spring Boot 3.5 web application designed to manage clients and their associated phone numbers. It follows a clean layered architecture using the MVC pattern (Controller → Service → Repository → Model) and uses Thymeleaf for server-side rendering with a Bootstrap-based user interface.

---

## Architecture

- Framework: Spring Boot
- Pattern: MVC (Model–View–Controller)
- Template Engine: Thymeleaf
- Persistence Layer: Spring Data JPA
- Structure:
    - Controller Layer → Handles HTTP requests
    - Service Layer → Contains business logic
    - Repository Layer → Manages database operations
    - Model Layer → Defines entities (Cliente, Telefono)

---

## Core Features

### Client Management
- List all clients in a structured table view.
- Display client information:
    - First Name
    - Last Name (Paternal and Maternal)
    - RFC
    - Active Status
- Create new clients.
- Edit existing clients.
- View client details.
- Activate or deactivate clients.
- Filter clients by status (All / Active / Inactive).

### Phone Management
- Associate multiple phone numbers to a client.
- Create, retrieve, and delete phone records.
- Service layer prepared for validation logic (e.g., phone number format validation).

---

## User Interface

- Clean Bootstrap-based layout.
- Responsive client listing table.
- Action buttons: View, Edit, Activate/Deactivate.
- Navigation between clients and phone sections.

---

## Technical Highlights

- Clean separation of concerns.
- Service layer abstraction for business logic.
- Repository pattern using Spring Data JPA.
- Prepared structure for scalability and REST exposure.

---

## Future Improvements

- REST API endpoints (JSON-based version).
- Validation rules for RFC and phone format.
- Pagination and search functionality.
- Spring Security integration (authentication & authorization).
- DTO layer for better API abstraction.
- Soft delete strategy.
- Integration and unit testing.
- Production-ready deployment configuration.

---

This application demonstrates enterprise-ready backend architecture, proper layering, and scalable design principles suitable for real-world software development environments.
