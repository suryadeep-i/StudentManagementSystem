package com.StudentManagement.Backend.dto.login;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String authToken;
    private String role;
    private String firstName;
}
