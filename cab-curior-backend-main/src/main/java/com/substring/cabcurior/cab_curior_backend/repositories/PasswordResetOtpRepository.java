package com.substring.cabcurior.cab_curior_backend.repositories;

import com.substring.cabcurior.cab_curior_backend.entities.PasswordResetOtp;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PasswordResetOtpRepository extends JpaRepository<PasswordResetOtp,Long> {

    Optional<PasswordResetOtp> findByEmail(String email);
    Optional<PasswordResetOtp> findByEmailAndOtp(String email ,String otp);
}
