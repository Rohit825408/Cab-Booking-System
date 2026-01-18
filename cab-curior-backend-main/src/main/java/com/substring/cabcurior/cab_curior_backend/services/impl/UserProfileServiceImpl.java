package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileDto;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.entities.UserProfile;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.UserProfileRepository;
import com.substring.cabcurior.cab_curior_backend.services.UserProfileService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {
    private final UserProfileRepository profileRepository;


    @Override
    public UserProfileDto getProfile() {
        User user = SecurityUtil.getCurrentUser();
        UserProfile profile = profileRepository.findByUser(user).orElseThrow(()-> new ResourseNotFoundException("profile not find"));
        UserProfileDto dto = new UserProfileDto();
        dto.setName(profile.getName());
        dto.setPhone(profile.getPhone());
        dto.setEmailVerified(String.valueOf(profile.isEmailVerified()));
        dto.setProfileImageUrl(profile.getProfileImageUrl());

        return dto;
    }

    @Override
    public void uploadProfileImage(MultipartFile file) {

        User user = SecurityUtil.getCurrentUser();
        UserProfile profile = profileRepository.findByUser(user).orElseThrow(()-> new RuntimeException("profile not find"));

        profile.setProfileImageUrl("http://localhost:8080/uploads/" +file.getOriginalFilename());

    }
}
