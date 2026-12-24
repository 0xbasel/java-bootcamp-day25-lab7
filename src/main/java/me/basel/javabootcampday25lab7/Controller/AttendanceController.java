package me.basel.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import me.basel.javabootcampday25lab7.Api.ApiResponse;
import me.basel.javabootcampday25lab7.Model.Attendance;
import me.basel.javabootcampday25lab7.Service.AttendanceService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAttendances() {
        return ResponseEntity.status(200).body(attendanceService.getAllAttendances());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAttendance(@RequestBody @Valid Attendance attendance, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isAdded = attendanceService.addAttendance(attendance);
        if (isAdded) {
            return ResponseEntity.status(200).body(new ApiResponse("Attendance added successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Attendance already exists with that id"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAttendance(@PathVariable String id, @RequestBody @Valid Attendance attendance, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        boolean isUpdated = attendanceService.updateAttendance(id, attendance);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Attendance updated successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Attendance not found with that id"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAttendance(@PathVariable String id) {
        boolean isDeleted = attendanceService.deleteAttendance(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Attendance deleted successfully"));
        }

        return ResponseEntity.status(400).body(new ApiResponse("Attendance not found with that id"));
    }

    @GetMapping("/get-absences/{studentId}")
    public ResponseEntity<?> getAbsencesByStudentId(@PathVariable String studentId) {
        List<Attendance> absencesByStudentId = attendanceService.getAbsencesByStudentId(studentId);
        if (absencesByStudentId.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Absences not found for that student"));
        }

        return ResponseEntity.status(200).body(absencesByStudentId);
    }

    @GetMapping("/get-by-date/{date}")
    public ResponseEntity<?> getAttendancesByDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        List<Attendance> attendancesByDate = attendanceService.getAttendancesByDate(date);
        if (attendancesByDate.isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("Attendances not found on that date"));
        }

        return ResponseEntity.status(200).body(attendancesByDate);
    }

    @PutMapping("/mark-absent/{id}")
    public ResponseEntity<?> markAbsent(@PathVariable String id) {
        int markStatus = attendanceService.markAbsent(id);
        return switch (markStatus) {
            case 1 -> ResponseEntity.status(200).body(new ApiResponse("Attendance marked as absent successfully"));
            case 2 -> ResponseEntity.status(400).body(new ApiResponse("Attendance already marked as absent"));
            default -> ResponseEntity.status(400).body(new ApiResponse("Attendance not found with that id"));
        };
    }

    @GetMapping("/get-absence-percentage/{studentId}")
    public ResponseEntity<?> getAbsencePercentage(@PathVariable String studentId) {
        double absencePercentage = attendanceService.getAbsencePercentage(studentId);
        if (absencePercentage == -1) {
            return ResponseEntity.status(400).body(new ApiResponse("Attendances not found for that student"));
        }

        String formattedPercentage = String.format("%.2f", absencePercentage);  // 2 digits after the point
        return ResponseEntity.status(200).body(new ApiResponse("Absence percentage: " + formattedPercentage + "%"));
    }
}
