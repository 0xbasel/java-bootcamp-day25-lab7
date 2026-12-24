package me.basel.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.basel.javabootcampday25lab7.Api.ApiResponse;
import me.basel.javabootcampday25lab7.Model.Student;
import me.basel.javabootcampday25lab7.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = studentService.addStudent(student);
        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Student already exists with that id"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = studentService.updateStudent(id, student);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Student not found with that id"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id) {
        boolean isDeleted = studentService.deleteStudent(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Student not found with that id"));
    }

    @PutMapping("/assign-instructor/{studentId}/{instructorId}")
    public ResponseEntity<?> assignInstructor(@PathVariable String studentId, @PathVariable String instructorId) {
        int assignStatus = studentService.assignInstructor(studentId, instructorId);
        return switch (assignStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Instructor assigned successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Instructor already assigned to this student"));
            case 3 -> ResponseEntity.status(400).body(new ApiResponse("Instructor not found with that id"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Student not found with that id"));
        };
    }

    @PutMapping("/remove-instructor/{id}")
    public ResponseEntity<?> removeInstructor(@PathVariable String id) {
        int removeStatus = studentService.removeInstructor(id);
        return switch (removeStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Instructor removed successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Student does not have an instructor"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Student not found with that id"));
        };
    }

    @GetMapping("/get-by-instructor/{instructorId}")
    public ResponseEntity<?> getStudentsByInstructorId(@PathVariable String instructorId) {
        List<Student> studentsByInstructorId = studentService.getStudentsByInstructorId(instructorId);
        if (studentsByInstructorId.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Students not found for that instructor"));
        }

        return ResponseEntity.status(200).body(studentsByInstructorId);
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> getStudentsByName(@PathVariable String name) {
        List<Student> studentsByName = studentService.getStudentsByName(name);
        if (studentsByName.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Students not found with that name"));
        }

        return ResponseEntity.status(200).body(studentsByName);
    }
}
