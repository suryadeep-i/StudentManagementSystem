package com.StudentManagement.Backend.dto.users;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Builder
public class UserUpdateRequest {
    @NotBlank(message = "User Role should not be empty")
    private String role;
    private String dateOfBirth;
    private String gender;
    private String phoneNumber;
}
