package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileDto;
import org.springframework.web.multipart.MultipartFile;

public interface UserProfileService{
    UserProfileDto getProfile();
    void uploadProfileImage(MultipartFile file);


}
