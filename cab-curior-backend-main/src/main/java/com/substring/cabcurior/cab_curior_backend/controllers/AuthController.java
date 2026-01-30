package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.*;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.AuthService;
//import com.substring.cabcurior.cab_curior_backend.services.EmailService;
import com.substring.cabcurior.cab_curior_backend.services.EmailService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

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


    @GetMapping("/verify-email")
    public ResponseEntity<String> verifyEmail(@RequestParam String token) {
        authService.verifyEmail(token);
        return ResponseEntity.ok("Email verified successfully");
    }

    @PostMapping("/resend-verification")
    public ResponseEntity<String> resendVerification(@RequestBody Map<String, String> request) {

        authService.resendVerificationEmail(request.get("email"));

        return ResponseEntity.ok("Verification email resent successfully");
    }

    @PostMapping("/forgot-password-otp")
    public ResponseEntity<String> sendOtp(
            @RequestBody ForgetPasswordOtpRequest request) {

        authService.sendForgotPasswordOtp(request.getEmail());
        return ResponseEntity.ok("OTP sent to email");
    }

    @PostMapping("/reset-password-otp")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordOtpRequest request) {

        authService.resetPasswordWithOtp(
                request.getEmail(),
                request.getOtp(),
                request.getNewPassword()
        );

        return ResponseEntity.ok("Password reset successful");
    }
}



