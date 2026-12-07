package com.StudentManagement.Backend.controller;

import com.StudentManagement.Backend.dto.login.LoginRequest;
import com.StudentManagement.Backend.dto.login.LoginResponse;
import com.StudentManagement.Backend.service.LoginService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class LoginController {

    private final LoginService loginService;

    public LoginController( LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> generateToken(@RequestBody LoginRequest loginRequest){
        LoginResponse loginResponse=loginService.generateToken(loginRequest);
        return ResponseEntity.status(HttpStatus.OK).body(loginResponse);
    }
}
