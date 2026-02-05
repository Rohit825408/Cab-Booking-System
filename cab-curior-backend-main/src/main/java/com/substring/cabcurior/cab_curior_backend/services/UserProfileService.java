package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.EditUserProfileRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileRequestDto;
import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileResponseDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface UserProfileService {

    UserProfileResponseDto completeProfile(
            Long userId,
            UserProfileRequestDto dto,
            MultipartFile profileImage
    ) throws IOException;

    UserProfileResponseDto updateProfileImage(
            Long userId,
            MultipartFile profileImage
    ) throws IOException;

    UserProfileResponseDto getProfile(Long userId);

    UserProfileResponseDto editProfile(
            Long userId,
            EditUserProfileRequestDto requestDto
    );
}
