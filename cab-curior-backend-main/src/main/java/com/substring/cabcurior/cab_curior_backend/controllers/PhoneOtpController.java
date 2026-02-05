package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.services.PhoneOtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/otp")
@RequiredArgsConstructor
public class PhoneOtpController {

    private final PhoneOtpService phoneOtpService;

    @PostMapping("/send")
    public ResponseEntity<?> sendOtp(@RequestParam String phone) {
        phoneOtpService.sendOtp(phone);
        return ResponseEntity.ok("OTP sent");
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyOtp(
            @RequestParam String phone,
            @RequestParam String otp) {

        phoneOtpService.verifyOtp(phone, otp);
        return ResponseEntity.ok("Phone verified");
    }
}
