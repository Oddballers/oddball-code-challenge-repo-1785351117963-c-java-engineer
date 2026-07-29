# oddball-code-challenge-repo-1785351117963-c-java-engineer

# Java Engineer Coding Challenge

## Problem Description
This coding challenge is designed for a **Java Engineer** position and is tailored for **Java** development at an **intermediate level**. The goal is to build a small REST API using **Java** and **Spring Boot** that manages a simple task tracker.

The challenge is intended to be completable in **90 minutes**. You will extend the provided starter project to implement core business logic and REST endpoints for managing tasks.

While the role focus is Java Engineer, the broader engineering environment may interact with systems built using C# and ASP-based services, so clear API design and maintainable backend code are important. Your implementation should stay focused on **Java** and **Spring Boot**.

## Requirements
Implement the following features in the provided Spring Boot project:

1. Create a `Task` model with the following fields:
   - `id` (Long)
   - `title` (String)
   - `completed` (boolean)

2. Implement in-memory task management with the following operations:
   - Add a new task
   - Retrieve all tasks
   - Retrieve a task by ID
   - Mark a task as completed

3. Expose the following REST endpoints:
   - `GET /tasks` — return all tasks
   - `GET /tasks/{id}` — return a single task by ID
   - `POST /tasks` — create a new task
   - `PUT /tasks/{id}/complete` — mark a task as completed

4. Return appropriate HTTP status codes:
   - `200 OK` for successful reads and updates
   - `201 Created` for successful creation
   - `404 Not Found` when a task does not exist
   - `400 Bad Request` for invalid input

5. Keep the implementation simple and clean. Persistence is **not** required; use in-memory storage only.

## Technical Specifications
- Language: **Java**
- Framework: **Spring Boot**
- Build Tool: **Maven**
- Java Version: **17**

Starter files are provided in:
- `pom.xml`
- `src/main/java/com/example/tasktracker/TaskTrackerApplication.java`
- `src/main/java/com/example/tasktracker/model/Task.java`
- `src/main/java/com/example/tasktracker/controller/TaskController.java`
- `src/main/java/com/example/tasktracker/service/TaskService.java`

You may add additional classes if needed, but keep the solution appropriately scoped for a 90-minute exercise.

## Evaluation Criteria
Your submission will be evaluated based on:

- Correctness of the REST API behavior
- Code quality and readability
- Appropriate use of Spring Boot conventions
- Handling of edge cases and invalid input
- Clear separation of concerns between controller and service layers
- Maintainability appropriate for an intermediate backend engineering task

## Submission Instructions
1. Complete the implementation in the provided starter files.
2. Ensure the project builds and runs successfully with Maven.
3. Submit the full project as a zip file or repository.
4. Include brief notes if you made any assumptions or added small enhancements.
