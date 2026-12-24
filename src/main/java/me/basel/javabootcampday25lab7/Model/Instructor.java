package me.basel.javabootcampday25lab7.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Instructor {

    @NotEmpty(message = "ID must not be empty")
    @Size(min = 3, max = 16, message = "ID size must be between 3 and 16")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    @Size(max = 20, message = "Name size must be at most 20")
    private String name;

    @NotEmpty(message = "Specialty must not be empty")
    private String specialty;
}
