package me.basel.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.basel.javabootcampday25lab7.Api.ApiResponse;
import me.basel.javabootcampday25lab7.Model.Instructor;
import me.basel.javabootcampday25lab7.Service.InstructorService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instructor")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllInstructors() {
        return ResponseEntity.status(200).body(instructorService.getAllInstructors());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addInstructor(@RequestBody @Valid Instructor instructor, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = instructorService.addInstructor(instructor);
        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Instructor added successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Instructor already exists with that id"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateInstructor(@PathVariable String id, @RequestBody @Valid Instructor instructor, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = instructorService.updateInstructor(id, instructor);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Instructor updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Instructor not found with that id"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteInstructor(@PathVariable String id) {
        boolean isDeleted = instructorService.deleteInstructor(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Instructor deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Instructor not found with that id"));
    }

    @GetMapping("/get-by-specialty/{specialty}")
    public ResponseEntity<?> getInstructorsBySpecialty(@PathVariable String specialty) {
        List<Instructor> instructorsBySpecialty = instructorService.getInstructorsBySpecialty(specialty);
        if (instructorsBySpecialty.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Instructors not found by that specialty"));
        }

        return ResponseEntity.status(200).body(instructorsBySpecialty);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getInstructorById(@PathVariable String id) {
        Instructor instructor = instructorService.getInstructorById(id);
        if (instructor == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Instructor not found with that id"));
        }

        return ResponseEntity.status(200).body(instructor);
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> getInstructorsByName(@PathVariable String name) {
        List<Instructor> instructorsByName = instructorService.getInstructorsByName(name);
        if (instructorsByName.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Instructors not found with that name"));
        }

        return ResponseEntity.status(200).body(instructorsByName);
    }

    @PutMapping("/change-specialty/{id}/{specialty}")
    public ResponseEntity<?> changeSpecialty(@PathVariable String id, @PathVariable String specialty) {
        int changeStatus = instructorService.changeSpecialty(id, specialty);
        return switch (changeStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Specialty changed successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Instructor already has that specialty"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Instructor not found with that id"));
        };
    }
}
