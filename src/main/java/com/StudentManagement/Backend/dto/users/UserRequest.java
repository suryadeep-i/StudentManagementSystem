package com.StudentManagement.Backend.dto.users;

import jakarta.validation.constraints.Email;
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
public class UserRequest {
    @NotBlank(message = "Username should not be empty")
    private String username;
    @NotBlank(message = "Password should not be empty")
    private String password;
    @NotBlank(message = "Email should not be empty")
    @Email(message = "Email should be in correct format")
    private String email;
    @NotBlank(message = "Role should not be empty")
    private String role;

}
