package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.entities.Document;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentStatus;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentType;
import com.substring.cabcurior.cab_curior_backend.repositories.DocumentRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.DocumentService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;

    private static final String DOC_DIR = "uploads/docs/";

    @Override
    public Document uploadDocument(DocumentType type, MultipartFile file) throws IOException {

        User user = SecurityUtil.getCurrentUser();

        String fileName = type.name() + "_" + user.getId() + "_" + file.getOriginalFilename();
        Path path = Paths.get(DOC_DIR + fileName);

        Files.createDirectories(path.getParent());
        Files.write(path, file.getBytes());

        Document document = documentRepository
                .findByUserAndType(user, type)
                .orElse(Document.builder().user(user).type(type).build());

        document.setFileUrl(path.toString());
        document.setStatus(DocumentStatus.PENDING);

        return documentRepository.save(document);
    }
}

