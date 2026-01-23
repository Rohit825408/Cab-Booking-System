package com.substring.cabcurior.cab_curior_backend.services;


import com.substring.cabcurior.cab_curior_backend.entities.Document;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentType;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface DocumentService {
    Document uploadDocument(DocumentType type, MultipartFile file) throws IOException;
}
