# Task Manager - Spring Boot + Frontend

A simple task management application built with Spring Boot backend and HTML/CSS/JavaScript frontend.

## Features

- ✅ Add new tasks with title and description
- ✅ View all tasks in a beautiful interface
- ✅ Mark tasks as complete/incomplete
- ✅ Delete tasks
- ✅ Real-time updates using Fetch API
- ✅ Responsive design for mobile and desktop

## Prerequisites

Before running this application, make sure you have:

1. **Java JDK 8 or higher** installed
2. **Maven** installed
3. **Web browser** (Chrome, Firefox, Safari, Edge)

## Quick Start

### 1. Start the Spring Boot Application

Open a terminal/command prompt in the project directory and run:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 2. Access the Web Interface

Open your web browser and navigate to:
```
http://localhost:8080
```

## API Endpoints

The Spring Boot application provides these REST endpoints:

- `GET /api/tasks` - Get all tasks
- `POST /api/tasks` - Create a new task
- `PUT /api/tasks/{id}` - Toggle task completion
- `DELETE /api/tasks/{id}` - Delete a task

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/taskmanager/
│   │       ├── TaskManagerApplication.java  # Main Spring Boot app
│   │       ├── Task.java                    # Task model
│   │       └── TaskController.java          # REST API controller
│   └── resources/
│       └── static/
│           ├── index.html                   # Main HTML page
│           ├── styles.css                   # CSS styling
│           └── script.js                    # JavaScript functionality
```

## How It Works

1. **Frontend**: HTML form for adding tasks, JavaScript for API calls
2. **Backend**: Spring Boot REST API with in-memory task storage
3. **Communication**: Fetch API for HTTP requests between frontend and backend
4. **Real-time Updates**: Tasks list refreshes automatically after each operation

## Customization

- Modify `styles.css` to change the appearance
- Update `script.js` to add new functionality
- Extend `TaskController.java` to add new API endpoints
- Modify `Task.java` to add new task properties

## Troubleshooting

### Common Issues

1. **Port 8080 already in use**: Change the port in `application.properties` or stop other services
2. **Java not found**: Make sure Java is installed and in your PATH
3. **Maven not found**: Install Maven or use the Maven wrapper

### Port Configuration

To change the default port, create `src/main/resources/application.properties`:

```properties
server.port=8081
```

## Technologies Used

- **Backend**: Spring Boot 2.7.0, Java 8+
- **Frontend**: HTML5, CSS3, JavaScript (ES6+)
- **Build Tool**: Maven
- **API**: RESTful web services
- **Communication**: Fetch API

## Learning Objectives

This project demonstrates:
- REST API development with Spring Boot
- Frontend-backend integration
- Asynchronous JavaScript with Fetch API
- DOM manipulation and event handling
- Modern CSS styling and responsive design
- JSON data handling
- Error handling and user feedback
