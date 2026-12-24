package me.basel.javabootcampday25lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Attendance {

    @NotEmpty(message = "The attendance ID must not be empty")
    @Size(min = 3, message = "The attendance ID must be at least 3")
    private String attendanceId;

    @NotEmpty(message = "Student ID must not be empty")
    private String studentId;

    @NotNull(message = "Date must not be null")
    @PastOrPresent(message = "Date must be in the past or present")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    private boolean absent;
}
