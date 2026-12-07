package com.StudentManagement.Backend.dto.student;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Builder
public class StudentResponse {
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String gender;
}
