package com.substring.cabcurior.cab_curior_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name ="documents")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class DocumentUploads {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String documentType;
    private String documentUrl;
    private boolean verified;

    @ManyToOne
    private User user;

}
