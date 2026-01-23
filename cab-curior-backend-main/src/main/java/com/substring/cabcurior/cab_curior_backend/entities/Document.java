package com.substring.cabcurior.cab_curior_backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentStatus;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "document_type", length = 50)
    private DocumentType type;

    private String fileUrl;

    @Enumerated(EnumType.STRING)
    private DocumentStatus status;

    private Boolean verified = false;

    private LocalDateTime uploadedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")   // ONLY THIS
    @JsonIgnore
    private User user;
}



