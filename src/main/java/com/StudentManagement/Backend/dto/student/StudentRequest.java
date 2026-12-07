package com.StudentManagement.Backend.dto.student;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Builder
public class StudentRequest {
    @NotBlank(message = "FirstName should not be empty")
    private String firstName;
    @NotBlank(message = "LastName should not be empty")
    private String lastName;
    @Past(message = "Date of birth must be a past date")
    private LocalDate dateOfBirth;
    @Pattern(regexp = ".*\\b(?:male|female|others)\\b.*", message = "Must contain an allowed gender")
    private String gender;
}
