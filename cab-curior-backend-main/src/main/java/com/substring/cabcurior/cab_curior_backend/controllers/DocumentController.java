package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.enums.DocumentType;
import com.substring.cabcurior.cab_curior_backend.services.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/v2/profile/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService documentService;

    @PostMapping("/{type}")
    public ResponseEntity<?> uploadDocument(
            @PathVariable DocumentType type,
            @RequestParam MultipartFile file) throws IOException {

        return ResponseEntity.ok(documentService.uploadDocument(type, file));
    }
}





