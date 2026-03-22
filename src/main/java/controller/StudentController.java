package controller;

import model.Student;
import exception.StudentNotFoundException;
import exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Invalid ID");
        }

        if (id != 1) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }

        return new Student(1, "Hasini", "CSE");
    }
}