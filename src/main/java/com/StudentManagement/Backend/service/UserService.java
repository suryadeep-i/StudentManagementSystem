package com.StudentManagement.Backend.service;

import com.StudentManagement.Backend.dto.users.UserRequest;
import com.StudentManagement.Backend.dto.users.UserResponse;
import com.StudentManagement.Backend.entity.Users;
import com.StudentManagement.Backend.exception.AppException;
import com.StudentManagement.Backend.mapper.UserMapper;
import com.StudentManagement.Backend.repository.UserRepository;
import com.StudentManagement.Backend.util.enums.ROLES;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        Optional<Users> users= userRepository.findByUsername(userRequest.getUsername());
        if(users.isPresent()){
            throw new AppException("User is already found with username: "+userRequest.getUsername(), HttpStatus.BAD_REQUEST);
        }
        if(!Arrays.stream(ROLES.values()).anyMatch(role->role.toString().equalsIgnoreCase(userRequest.getRole()))){
            throw new AppException("Please provide the role of the following list "+ Arrays.toString(ROLES.values()),HttpStatus.BAD_REQUEST);
        }
        if(userRepository.findByEmail(userRequest.getEmail()).isPresent()){
            throw new AppException("User is already found with provided email: "+userRequest.getEmail(), HttpStatus.BAD_REQUEST);
        }
        Users user = userRepository.save(userMapper.toMapEntity(userRequest));
        return userMapper.toResponseEntity(user);
    }

    public UserResponse getUserById(Long id) {
        Optional<Users> users= userRepository.findById(id);
        if(users.isEmpty()){
            throw new AppException("User is not found with id: "+id,HttpStatus.NOT_FOUND);
        }
        return userMapper.toResponseEntity(users.get());
    }

    public UserResponse getUserByUsername(String username) {
        Optional<Users> users= userRepository.findByUsername(username);
        if(users.isEmpty()){
            throw new AppException("User is not found with username: "+username,HttpStatus.NOT_FOUND);
        }
        return userMapper.toResponseEntity(users.get());
    }

    public List<UserResponse> allusers(){
        List<Users> allusers = userRepository.findAll();
        List<UserResponse> userResponses = new ArrayList<>();
        if(allusers.isEmpty()){
            throw new AppException("No Users is found in DB",HttpStatus.NOT_FOUND);
        }

        for(Users user: allusers){
            userResponses.add(userMapper.toResponseEntity(user));
        }

        return userResponses;
    }

}
