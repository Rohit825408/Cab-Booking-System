package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileDto;
import com.substring.cabcurior.cab_curior_backend.services.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v2/profile")
@RequiredArgsConstructor
public class UserProfileController {
    private final UserProfileService profileService;


    @GetMapping
    private ResponseEntity<UserProfileDto> getProfile(){
        return ResponseEntity.ok(profileService.getProfile());

    }
    @PostMapping("/upload-image")
    public ResponseEntity<String> uploadImage(
            @RequestParam MultipartFile image
    ) {
        profileService.uploadProfileImage(image);
        return ResponseEntity.ok("Profile image uploaded");
    }
}