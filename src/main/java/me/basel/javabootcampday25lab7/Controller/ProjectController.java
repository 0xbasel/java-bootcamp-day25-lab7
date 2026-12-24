package me.basel.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.basel.javabootcampday25lab7.Api.ApiResponse;
import me.basel.javabootcampday25lab7.Model.Project;
import me.basel.javabootcampday25lab7.Service.ProjectService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/project")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllProjects() {
        return ResponseEntity.status(200).body(projectService.getAllProjects());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = projectService.addProject(project);
        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Project added successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Project already exists with that id"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProject(@PathVariable String id, @RequestBody @Valid Project project, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = projectService.updateProject(id, project);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Project updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Project not found with that id"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id) {
        boolean isDeleted = projectService.deleteProject(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Project deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Project not found with that id"));
    }

    @PutMapping("/submit/{id}")
    public ResponseEntity<?> submitProject(@PathVariable String id) {
        int submitStatus = projectService.submitProject(id);
        return switch (submitStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Project submitted successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Project already submitted"));
            case 3 -> ResponseEntity.status(400).body(new ApiResponse("Project deadline has passed"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Project not found with that id"));
        };
    }

    @GetMapping("/get-by-student/{studentId}")
    public ResponseEntity<?> getProjectsByStudentId(@PathVariable String studentId) {
        List<Project> projectsByStudentId = projectService.getProjectsByStudentId(studentId);
        if (projectsByStudentId.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Projects not found for that student"));
        }

        return ResponseEntity.status(200).body(projectsByStudentId);
    }

    @GetMapping("/get-overdue")
    public ResponseEntity<?> getOverdueProjects() {
        List<Project> overdueProjects = projectService.getOverdueProjects();
        if (overdueProjects.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Overdue projects not found"));
        }

        return ResponseEntity.status(200).body(overdueProjects);
    }

    @PutMapping("/extend-deadline/{id}/{deadline}")
    public ResponseEntity<?> extendDeadline(@PathVariable String id, @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate deadline) {
        int extendStatus = projectService.extendDeadline(id, deadline);
        return switch (extendStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Project deadline extended successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Project already submitted"));
            case 3 -> ResponseEntity.status(400).body(new ApiResponse("New deadline must be after the current deadline"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Project not found with that id"));
        };
    }
}
