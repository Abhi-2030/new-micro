package com.example.student;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final List<Student> students = new CopyOnWriteArrayList<>(List.of(
        new Student(1L, "Rahul", "Information Technology"),
        new Student(2L, "Amit", "Computer Science")
    ));
    private final AtomicLong ids = new AtomicLong(2);

    @GetMapping
    public List<Student> all() {
        return students;
    }

    @PostMapping
    public Student add(@RequestBody StudentRequest request) {
        Student student = new Student(ids.incrementAndGet(), request.name(), request.department());
        students.add(student);
        return student;
    }

    public record Student(long id, String name, String department) {}
    public record StudentRequest(String name, String department) {}
}
