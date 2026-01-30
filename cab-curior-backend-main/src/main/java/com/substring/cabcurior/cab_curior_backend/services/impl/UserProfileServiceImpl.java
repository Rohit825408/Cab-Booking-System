package com.substring.cabcurior.cab_curior_backend.services.impl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.substring.cabcurior.cab_curior_backend.dtos.EditUserProfileRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileResponseDto;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.entities.UserProfile;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.UserProfileRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.UserProfileService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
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

        UserProfile profile = userProfileRepository
                .findByUserIdWithUser(userId)
                .orElse(new UserProfile());

        profile.setUser(user);
        profile.setName(requestDto.getName());
        profile.setPhone(requestDto.getPhone());
        profile.setGender(requestDto.getGender());
        profile.setProfileCompleted(true);
        user.setDob(requestDto.getDob());

        // ===== IMAGE UPLOAD =====
        if (profileImage != null && !profileImage.isEmpty()) {

            Files.createDirectories(Paths.get(IMAGE_UPLOAD_DIR));

            String fileName = UUID.randomUUID() + "_" + profileImage.getOriginalFilename();
            Path imagePath = Paths.get(IMAGE_UPLOAD_DIR + fileName);

            Files.write(imagePath, profileImage.getBytes());

            profile.setProfileImageUrl("/" + IMAGE_UPLOAD_DIR + fileName);
        }

        UserProfile savedProfile = userProfileRepository.save(profile);

        return mapToResponse(savedProfile);
    }

    // ================= GET PROFILE =================
    @Override
    public UserProfileResponseDto getProfile(Long userId) {

        UserProfile profile = userProfileRepository
                .findByUserIdWithUser(userId)
                .orElseThrow(() ->
                        new ResourseNotFoundException("Profile not found for userId: " + userId));

        return mapToResponse(profile);
    }

    @Override
    public UserProfileResponseDto editProfile(Long userId, EditUserProfileRequestDto requestDto) {

        // fetch user
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourseNotFoundException("User not found"));

        // fetch userProfile
        UserProfile profile = userProfileRepository.findByUserIdWithUser(user.getId()).orElseThrow(()-> new ResourseNotFoundException("profile not found"));

        if (requestDto.getEmail() != null){
            user.setEmail(requestDto.getEmail());
            user.isEmailVerified(); // email changed -> re-verify

        }
        if (requestDto.getDob() != null){
            user.setDob(requestDto.getDob());
        }
        userRepository.save(user);

        if (requestDto.getName() != null){
            profile.setName(requestDto.getName());
        }

        if (requestDto.getGender() != null){
            profile.setGender(requestDto.getGender());
        }
        userProfileRepository.save(profile);
        return mapToResponse(profile);

    }


    // ================= MAPPER =================

    private UserProfileResponseDto mapToResponse(UserProfile profile) {

        User user = profile.getUser();

        UserProfileResponseDto dto = new UserProfileResponseDto();
        dto.setUserId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setName(profile.getName());
        dto.setDob(user.getDob());
        dto.setGender(profile.getGender());
        dto.setPhone(profile.getPhone());
        dto.setProfileImageUrl(profile.getProfileImageUrl());
        dto.setProfileCompleted(profile.isProfileCompleted());
        dto.setEmailVerified(user.isEmailVerified());

        return dto;
    }

    @Override
    public UserProfileResponseDto updateProfileImage(
            Long userId,
            MultipartFile profileImage
    )throws IOException{
        if(profileImage == null || profileImage.isEmpty()){
            throw new RuntimeException("Profile image is required");

        }
        User user = userRepository.findById(userId).orElseThrow(()-> new ResourseNotFoundException("User not found"));

        UserProfile profile= userProfileRepository.findByUserIdWithUser(user.getId())
                .orElseThrow(()-> new ResourseNotFoundException("Profile not found"));

        //create folder if not exists
        Files.createDirectories(Paths.get(IMAGE_UPLOAD_DIR));

        //generate file name

        String fileName =UUID.randomUUID() + "_" + profileImage.getOriginalFilename();
        Path imagePath = Paths.get(IMAGE_UPLOAD_DIR + fileName);

        //save file
        Files.write(imagePath, profileImage.getBytes());

        // update DB
        profile.setProfileImageUrl("/" + IMAGE_UPLOAD_DIR +fileName);
        UserProfile saveProfile = userProfileRepository.save(profile);

        return mapToResponse(saveProfile);

    }



}
