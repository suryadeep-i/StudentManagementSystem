package com.StudentManagement.Backend.dto.users;

import com.StudentManagement.Backend.dto.instructor.InstructorResponse;
import com.StudentManagement.Backend.dto.student.StudentResponse;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@Data
@Builder
@JsonPropertyOrder({"id","username","email","role","instructor","student"})
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String role;
    private InstructorResponse instructor;
    private StudentResponse student;
}
