package com.StudentManagement.Backend.service;

import com.StudentManagement.Backend.dto.users.UserResponse;
import com.StudentManagement.Backend.entity.Users;
import com.StudentManagement.Backend.exception.AppException;
import com.StudentManagement.Backend.mapper.UserMapper;
import com.StudentManagement.Backend.repository.UserRepository;
import com.StudentManagement.Backend.util.enums.ROLES;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
// JUnit 5 Assertions (assertEquals, assertTrue, assertThrows, etc.)
import static org.junit.jupiter.api.Assertions.*;

// Mockito core methods (mock, when, verify, times, never, etc.)
import static org.mockito.Mockito.*;

// Mockito ArgumentMatchers (any, eq, anyString, anyInt, etc.)
import static org.mockito.ArgumentMatchers.*;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    UserRepository userRepository;
    @Mock
    UserMapper userMapper;
    @InjectMocks
    UserService userService;

    @Test
    void ValidateGetUserById() {
        //Prepare test data
        Long id=1L;
        Users users= Users.builder()
                .id(id)
                .username("demo")
                .email("demo@example.com")
                .role(ROLES.ADMIN)
                .build();
        UserResponse expectedUserResponse= UserResponse.builder()
                .id(id)
                .username("demo")
                .email("demo@example.com")
                .role(ROLES.ADMIN.toString())
                .build();

        //Arrange the dependencies
        when(userRepository.findById(id)).thenReturn(Optional.of(users));
        when(userMapper.toResponseEntity(users)).thenReturn(expectedUserResponse);

        //Send the actual test
        UserResponse actualUserResponse = userService.getUserById(id);

        //Assertions
        assertNotNull(actualUserResponse);
        assertEquals(actualUserResponse.getId(),expectedUserResponse.getId());
        assertEquals(actualUserResponse.getUsername(),expectedUserResponse.getUsername());

    }

    @Test
    void ValidateGetIdWithoutIdExisting(){
        //Prepare test data
        Long id=1L;

        when(userRepository.findById(id)).thenReturn(Optional.empty());

        AppException appException=Assertions.assertThrows(AppException.class,() ->userService.getUserById(id));
        assertEquals("User is not found with id: "+id,appException.getMessage());
        assertEquals(HttpStatus.NOT_FOUND,appException.getStatus());

    }
}