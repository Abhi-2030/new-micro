package com.example.student;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/courses")
public class CourseProxyController {
    private final RestClient client;

    public CourseProxyController(@Value("${course.service.url:http://localhost:8082}") String courseServiceUrl) {
        this.client = RestClient.builder().baseUrl(courseServiceUrl).build();
    }

    @GetMapping
    public ResponseEntity<String> getCourses() {
        try {
            String body = client.get().uri("/api/courses").retrieve().body(String.class);
            return ResponseEntity.ok(body);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("{\"message\":\"Course Service is unavailable\"}");
        }
    }
}
