package com.StudentManagement.Backend.dto.instructor;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Builder
public class InstructorResponse {
    private String firstName;
    private String lastName;
    private String phoneNumber;
}
