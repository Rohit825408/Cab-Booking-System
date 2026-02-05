package com.substring.cabcurior.cab_curior_backend.services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;

@Service
public class FileStorageService {

    private static final String PROFILE_DIR = "uploads/profile/";

    public String uploadProfileImage(MultipartFile file, Long userId) throws IOException {

        File dir = new File(PROFILE_DIR);
        if (!dir.exists()) dir.mkdirs();

        String fileName = "user_" + userId + "_" + file.getOriginalFilename();
        String fullPath = PROFILE_DIR + fileName;

        file.transferTo(new File(fullPath));

        return "/" + fullPath;
    }
}
