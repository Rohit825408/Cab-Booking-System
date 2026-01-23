//package com.substring.cabcurior.cab_curior_backend.services.impl;
//
//import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileRequestDto;
//import com.substring.cabcurior.cab_curior_backend.dtos.UserProfileResponseDto;
//import com.substring.cabcurior.cab_curior_backend.entities.User;
//import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
//import com.substring.cabcurior.cab_curior_backend.services.FileStorageService;
//import com.substring.cabcurior.cab_curior_backend.services.UserProfileServices;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//
//@Service
//@RequiredArgsConstructor
//public class UserProfileServiceImpl implements UserProfileServices {
//
//    private final UserRepository userRepository;
//    private final FileStorageService fileStorageService;
//
//    @Override
//    public UserProfileResponseDto completeProfile(
//            Long userId,
//            UserProfileRequestDto dto,
//            MultipartFile profileImage
//    ) throws IOException {
//
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        user.setName(dto.getName());
//        user.setDob(dto.getDob());
//        user.setGender(dto.getGender());
//
//        if (profileImage != null && !profileImage.isEmpty()) {
//            String imageUrl = fileStorageServices
//                    .uploadProfileImage(profileImage, userId);
//            user.setProfileImageUrl(imageUrl);
//        }
//
//        user.setProfileCompleted(true);
//        userRepository.save(user);
//
//        return mapToResponse(user);
//    }
//
//    @Override
//    public UserProfileResponseDto getProfile(Long userId) {
//
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        return mapToResponse(user);
//    }
//
//    private UserProfileResponseDto mapToResponse(User user) {
//        return UserProfileResponseDto.builder()
//                .userId(user.getId())
//                .email(user.getEmail())
//                .name(user.getName())
//                .dob(user.getDob())
//                .gender(user.getGender())
//                .profileImageUrl(user.getProfileImageUrl())
//                .profileCompleted(user.isProfileCompleted())
//                .build();
//    }
//}
