# Equipment Tracker

A full-stack web application to track equipment (name, type, status) with real-time updates across all open browser tabs using WebSockets.

Built as part of the EyeROV internship take-home assignment.

## Tech Stack

- **Backend:** Java, Spring Boot, Spring Data JPA, Spring WebSocket (STOMP + SockJS)
- **Frontend:** React (Vite), Axios, @stomp/stompjs, sockjs-client
- **Database:** MySQL

## Features

- Add, edit, delete, and list equipment items
- Real-time updates: when one tab changes an item's status, every open tab updates instantly via WebSockets
- Clean, color-coded UI showing equipment status (Active / Maintenance / Offline)

## Project Structure

```
equipment-tracker/
├── backend/     → Spring Boot application
├── frontend/    → React (Vite) application
└── README.md
```

## Prerequisites

Before running this project, make sure you have installed:

- Java 17 or higher
- Maven (or use the included `mvnw` wrapper)
- Node.js and npm
- MySQL Server

## Setup Instructions

### 1. Clone the repository

```bash
git clone https://github.com/DineshKarthikRajanD/Equipment-Tracker.git
cd equipment-tracker
```

### 2. Backend Setup

Navigate to the backend folder:

```bash
cd equipment-tracker-backend
```

Create a MySQL database (or let the app create it automatically):

```sql
CREATE DATABASE equipment_tracker;
```

Open `src/main/resources/application.properties` and update your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/equipment_tracker?createDatabaseIfNotExist=true
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

Run the backend:

```bash
./mvnw spring-boot:run
```

The backend will start on **http://localhost:8080**

### 3. Frontend Setup

In a new terminal, navigate to the frontend folder:

```bash
cd equipment-tracker-frontend
npm install
npm run dev
```

The frontend will start on **http://localhost:5173**

## How to Use

1. Open **http://localhost:5173** in your browser
2. Add a new equipment item using the form (Name, Type, Status)
3. Edit or delete items using the buttons in the table
4. Open the same URL in a second browser tab — any change made in one tab (status update, add, delete) will reflect instantly in the other tab, without refreshing

## API Endpoints

| Method | Endpoint            | Description          |
| ------ | ------------------- | -------------------- |
| GET    | /api/equipment      | Get all equipment    |
| GET    | /api/equipment/{id} | Get equipment by ID  |
| POST   | /api/equipment      | Create new equipment |
| PUT    | /api/equipment/{id} | Update equipment     |
| DELETE | /api/equipment/{id} | Delete equipment     |

## WebSocket

- Endpoint: `/ws`
- Broadcast topic: `/topic/equipment-updates`

Any create, update, or delete operation triggers a broadcast to this topic, which all connected clients are subscribed to — enabling real-time UI updates.

## Notes

- Bonus features (login, Docker) are marked as attempted/not attempted based on final submission state.

## Author

Dinesh Karthik Rajan D
