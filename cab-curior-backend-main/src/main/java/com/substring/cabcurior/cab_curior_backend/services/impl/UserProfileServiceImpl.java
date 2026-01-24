package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileResponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.entities.UserProfile;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.UserProfileRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final ObjectMapper objectMapper;

    private static final String IMAGE_UPLOAD_DIR = "uploads/profile-images/";

    // ================= COMPLETE PROFILE =================
    @Override
    public UserProfileResponseDto completeProfile(
            Long userId,
            UserProfileRequestDto requestDto,
            MultipartFile profileImage
    ) throws IOException {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourseNotFoundException("User not found with id: " + userId));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElse(new UserProfile());

        profile.setUser(user);
        profile.setName(requestDto.getName());
        profile.setGender(requestDto.getGender());
       // profile.setDob(requestDto.getDob());

        // ===== IMAGE UPLOAD =====
        if (profileImage != null && !profileImage.isEmpty()) {

            Files.createDirectories(Paths.get(IMAGE_UPLOAD_DIR));

            String fileName = UUID.randomUUID() + "_" + profileImage.getOriginalFilename();
            Path imagePath = Paths.get(IMAGE_UPLOAD_DIR + fileName);

            Files.write(imagePath, profileImage.getBytes());

            profile.setProfileImageUrl("/" + IMAGE_UPLOAD_DIR + fileName);
        }

        profile.setProfileCompleted(Boolean.parseBoolean(String.valueOf(true)));

        UserProfile savedProfile = userProfileRepository.save(profile);

        return mapToResponse(savedProfile);
    }

    // ================= GET PROFILE =================
    @Override
    public UserProfileResponseDto getProfile(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourseNotFoundException("User not found with id: " + userId));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() ->
                        new ResourseNotFoundException("Profile not found"));

        return mapToResponse(profile);
    }

    // ================= MAPPER =================
    private UserProfileResponseDto mapToResponse(UserProfile profile) {

        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setUserId(profile.getUser().getId());
        dto.setName(profile.getName());
        dto.setGender(profile.getGender());
        //dto.setDob(profile.getDob());
        dto.setProfileImageUrl(profile.getProfileImageUrl());
        dto.setProfileCompleted(profile.isProfileCompleted());

        return dto;
    }
}
