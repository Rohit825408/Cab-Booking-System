package com.substring.cabcurior.cab_curior_backend.services;

import org.springframework.web.multipart.MultipartFile;

public interface DocumentService {
    void uploadDocument(String type, MultipartFile file);


}
