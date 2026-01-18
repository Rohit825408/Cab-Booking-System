package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.entities.DocumentUploads;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.repositories.DocumentRepository;
import com.substring.cabcurior.cab_curior_backend.services.DocumentService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.swing.text.Document;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {
    private final DocumentRepository documentRepository;

    @Override
    public void uploadDocument(String type, MultipartFile file) {
        User user = SecurityUtil.getCurrentUser();
        String url = "http://localhost:8080/uploads/" + file.getOriginalFilename();

        DocumentUploads doc = new DocumentUploads();
        doc.setDocumentType(type);
        doc.setDocumentUrl(url);
        doc.setVerified(false);
        doc.setUser(user);

        documentRepository.save(doc);
    }
}
