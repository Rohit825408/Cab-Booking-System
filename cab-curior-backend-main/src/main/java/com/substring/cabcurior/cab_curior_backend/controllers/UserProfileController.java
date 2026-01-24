package com.substring.cabcurior.cab_curior_backend.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileRequestDto;
import com.substring.cabcurior.cab_curior_backend.services.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v2/profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;
    private final ObjectMapper objectMapper; // Jackson (already in Spring Boot)

    @PostMapping(
            value = "/complete",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> completeProfile(
            @RequestParam("userId") Long userId,
            @RequestParam("profileData") String profileData,
            @RequestParam(value = "profileImage", required = false) MultipartFile profileImage
    ) throws Exception {

        // 🔹 Convert JSON string → DTO
        UserProfileRequestDto dto =
                objectMapper.readValue(profileData, UserProfileRequestDto.class);

        return ResponseEntity.ok(
                userProfileService.completeProfile(userId, dto, profileImage)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getProfile(@PathVariable Long userId) {
        return ResponseEntity.ok(userProfileService.getProfile(userId));
    }
}
