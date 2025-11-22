package com.tss.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.security.dto.LoginDto;
import com.tss.security.dto.RegistrationDto;
import com.tss.security.dto.UserResponseDto;
import com.tss.security.exception.UserApiException;
import com.tss.security.service.AuthService;

@RestController
@RequestMapping("/app")
public class LoginController {
	
	@Autowired
	private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody RegistrationDto registrationDto) {
        try {
            UserResponseDto registeredUser = authService.register(registrationDto);
            return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
        } catch (UserApiException e) {
            return new ResponseEntity<>(null, e.getStatus());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody LoginDto loginDto) {
        try {
            String token = authService.login(loginDto);
            return new ResponseEntity<>(token, HttpStatus.OK);
        } catch (UserApiException e) {
            return new ResponseEntity<>(e.getMessage(), e.getStatus());
        }
    }
	
}
