package com.StudentManagement.Backend.controller;

import java.util.List;

import com.StudentManagement.Backend.constants.CONSTANTS;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.StudentManagement.Backend.dto.users.UserRequest;
import com.StudentManagement.Backend.dto.users.UserResponse;
import com.StudentManagement.Backend.service.UserService;


@RestController
@RequestMapping("/api/v1")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users/{id:\\d+}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('PRINCIPAL') or #id==authentication.principal.id")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id){
        UserResponse userResponse=userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }

    @GetMapping("/users/{username:[a-zA-Z]+}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('PRINCIPAL') or #username==authentication.name")
    public ResponseEntity<UserResponse> getUserByUsername(@PathVariable String username){
        UserResponse userResponse=userService.getUserByUsername(username);
        return ResponseEntity.status(HttpStatus.OK).body(userResponse);
    }

    @PostMapping(CONSTANTS.USER)
    @PreAuthorize("hasRole('ADMIN') or hasRole('PRINCIPAL')")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest userRequest){
        UserResponse userResponse = userService.createUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }

    @GetMapping(CONSTANTS.USER)
    @PreAuthorize("hasRole('ADMIN') or hasRole('PRINCIPAL')")
    public ResponseEntity<List<UserResponse>> allusers() {
        List<UserResponse> userResponses = userService.allusers();
        return ResponseEntity.status(HttpStatus.OK).body(userResponses);
    }
    
}
