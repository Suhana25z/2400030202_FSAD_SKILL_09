package com.klu.controller;

import com.klu.exception.InvalidInputException;
import com.klu.exception.StudentNotFoundException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public String getStudent(@PathVariable String id) {

        // Check if input is numeric
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Student ID must be a number");
        }

        int studentId = Integer.parseInt(id);

        // Dummy check
        if (studentId != 1) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return "Student Found: ID = 1, Name = John Doe";
    }
}