package com.StudentManagement.Backend.service;

import com.StudentManagement.Backend.config.MyUserDetails;
import com.StudentManagement.Backend.entity.Users;
import com.StudentManagement.Backend.exception.AppException;
import com.StudentManagement.Backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class MyUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Users> users= userRepository.findByUsername(username);
        if(users.isEmpty()){
            throw new AppException("User is not found with username: "+username, HttpStatus.NOT_FOUND);
        }
        return new MyUserDetails(users.get());
    }
}
