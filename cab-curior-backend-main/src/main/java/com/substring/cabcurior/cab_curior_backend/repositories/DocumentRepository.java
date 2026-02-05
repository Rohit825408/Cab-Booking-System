package com.substring.cabcurior.cab_curior_backend.repositories;


import com.substring.cabcurior.cab_curior_backend.entities.Document;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    Optional<Document> findByUserAndType(User user, DocumentType type);
}

