package com.main.controller;

import com.main.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @GetMapping("/")
    public String dashboard(){
        return "Welcome to Spring Boot";
    }

    @GetMapping("/students")
    public List<String> getAllStudents(){
        return List.of("Om", "Jay", "Jagdish");
    }

    @GetMapping("/student")
    public Student getStudent(){
        return new Student(1, "Om", "Java");
    }

}