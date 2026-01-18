package com.substring.cabcurior.cab_curior_backend.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name ="password_reset_otp")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PasswordResetOtp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;

    private String otp;

    private LocalDateTime expiryTime;
//    @OneToOne
//    @JoinColumn(name = "user_id")
//
//    private User user;



}
