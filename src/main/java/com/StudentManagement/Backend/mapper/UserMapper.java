package com.StudentManagement.Backend.mapper;

import com.StudentManagement.Backend.dto.instructor.InstructorResponse;
import com.StudentManagement.Backend.dto.student.StudentResponse;
import com.StudentManagement.Backend.dto.users.UserRequest;
import com.StudentManagement.Backend.dto.users.UserResponse;
import com.StudentManagement.Backend.entity.Instructor;
import com.StudentManagement.Backend.entity.Student;
import com.StudentManagement.Backend.entity.Users;
import com.StudentManagement.Backend.util.enums.ROLES;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    BCryptPasswordEncoder encode = new BCryptPasswordEncoder(12);

    public Users toMapEntity(UserRequest userRequest){

        return Users.builder()
                .username(userRequest.getUsername())
                .password(encode.encode(userRequest.getPassword()))
                .email(userRequest.getEmail())
                .role(ROLES.valueOf(userRequest.getRole()))
                .build();
    }

    public UserResponse toResponseEntity(Users users){
        return UserResponse.builder()
                .id(users.getId())
                .username(users.getUsername())
                .email(users.getEmail())
                .role(users.getRole().toString())
                .instructor(toInstructorResponse(users.getInstructor()))
                .student(toStudentResponse(users.getStudent()))
                .build();
    }

    public InstructorResponse toInstructorResponse(Instructor instructor){
        return instructor==null ? null : InstructorResponse.builder()
                .firstName(instructor.getFirstName())
                .lastName(instructor.getLastName())
                .phoneNumber(instructor.getPhoneNumber())
                .build();
    }

    public StudentResponse toStudentResponse(Student student){
        return student==null ? null : StudentResponse.builder()
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .gender(student.getGender().toString())
                .dateOfBirth(student.getDateOfBirth().toString())
                .build();
    }

}
