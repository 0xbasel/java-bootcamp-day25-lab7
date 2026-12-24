package me.basel.javabootcampday25lab7.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Project {

    @NotEmpty(message = "ID must not be empty")
    @Size(min = 3, max = 16, message = "ID size must be between 3 and 16")
    private String id;

    @NotEmpty(message = "Student ID must not be empty")
    private String studentId;

    @NotEmpty(message = "Title must not be empty")
    @Size(max = 100, message = "Title size must be at most 100")
    private String title;

    @NotNull(message = "Deadline must not be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate deadline;

    private boolean submitted;  // initially false, until submit
}
