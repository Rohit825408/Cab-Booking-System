package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.*;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.AuthService;
//import com.substring.cabcurior.cab_curior_backend.services.EmailService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthService authService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
//    @Autowired
//    private EmailService emailService;

    @PostMapping("/register")
    public ResponseEntity<UserDto>registerUser(@RequestBody UserDto userDto) throws IllegalAccessException {
        //UserDto savedUser = authService.registerUser(userDto);
        System.out.println("CONTROLLER DOB=" +userDto.getDob());
       // return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(userDto));

    }
    @PostMapping("/login")
    public ResponseEntity<LoginResponse>login(@RequestBody LoginRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String>forgotPassword(@RequestBody ForgetPasswordRequest request){
        authService.forgetPassword((request.getEmail()));
        return ResponseEntity.ok("otp send to email");

    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest request){
        authService.resetPasswordWithOtp(request.getEmail(),request.getOtp(),request.getNewPassword()
        );
        return ResponseEntity.ok("password reset successfully");
    }
}
