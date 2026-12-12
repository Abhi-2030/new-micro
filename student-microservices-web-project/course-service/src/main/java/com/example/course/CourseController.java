package com.example.course;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final List<Course> courses = List.of(
        new Course(101L, "AWS Cloud Computing", "Learn core AWS services"),
        new Course(102L, "DevOps Engineering", "Learn CI/CD and Kubernetes"),
        new Course(103L, "Java Development", "Learn Java and Spring Boot")
    );

    @GetMapping
    public List<Course> all() {
        return courses;
    }

    public record Course(long id, String name, String description) {}
}
