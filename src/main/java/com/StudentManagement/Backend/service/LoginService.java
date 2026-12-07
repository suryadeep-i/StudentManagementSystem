package com.StudentManagement.Backend.service;

import com.StudentManagement.Backend.dto.login.LoginRequest;
import com.StudentManagement.Backend.dto.login.LoginResponse;
import com.StudentManagement.Backend.entity.Users;
import com.StudentManagement.Backend.exception.AppException;
import com.StudentManagement.Backend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    private final JwtService jwtService;
    private final MyUserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;

    public LoginService(JwtService jwtService, MyUserDetailsService userDetailsService, UserRepository userRepository, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
    }

    public LoginResponse generateToken(LoginRequest loginRequest) {
        Optional<Users> users= userRepository.findByUsername(loginRequest.getUsername());
        if(users.isEmpty()){
            throw new AppException("User is not found with username: "+loginRequest.getUsername(), HttpStatus.NOT_FOUND);
        }
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new AppException("Username and password is not matching",HttpStatus.UNAUTHORIZED);
        }
        UserDetails userDetails= userDetailsService.loadUserByUsername(loginRequest.getUsername());
        String authToken = jwtService.generateToken(userDetails);
        LoginResponse loginResponse=new LoginResponse();
        loginResponse.setAuthToken(authToken);
        loginResponse.setRole(users.get().getRole().toString());
        loginResponse.setFirstName(users.get().getUsername());
        return loginResponse;
    }
}
