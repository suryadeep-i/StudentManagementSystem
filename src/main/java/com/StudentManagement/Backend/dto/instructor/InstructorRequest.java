package com.StudentManagement.Backend.dto.instructor;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Builder
public class InstructorRequest {
    @NotBlank(message = "FirstName should not be empty")
    private String firstName;
    @NotBlank(message = "LastName should not be empty")
    private String lastName;
    private String phoneNumber;
}
