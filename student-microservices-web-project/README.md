# Student & Course Microservices Web Application

A small web-based Java Spring Boot application with exactly two backend microservices.

- Student Service: serves the browser UI and student APIs (port 8081).
- Course Service: provides course APIs (port 8082).
- The Student Service forwards `/api/courses/**` requests to the Course Service.
- Data is stored in memory for this learning demo. Restarting services resets data.

## Requirements
- Java 17
- Maven 3.8+
- Docker (for containerization later)

## Run locally

Open terminal 1:
```bash
cd student-service
mvn clean package
java -jar target/student-service.war
```

Open terminal 2:
```bash
cd course-service
mvn clean package
java -jar target/course-service.war
```

Open in browser:
http://localhost:8081

The browser uses the Student Service as the single entry point. Course requests are proxied by Student Service to Course Service.

## Test APIs
```bash
curl http://localhost:8081/api/students
curl http://localhost:8081/api/courses
```

## Build WAR files
```bash
cd student-service && mvn clean package
cd ../course-service && mvn clean package
```
WAR outputs:
- `student-service/target/student-service.war`
- `course-service/target/course-service.war`

These are executable Spring Boot WAR files. They can be run with `java -jar`. For the later Docker/EKS deployment, each service will get its own Docker image and Kubernetes Deployment/Service.
