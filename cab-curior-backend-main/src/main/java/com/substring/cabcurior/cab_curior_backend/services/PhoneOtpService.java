package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.config.Msg91Config;
import com.substring.cabcurior.cab_curior_backend.entities.PhoneOtp;
import com.substring.cabcurior.cab_curior_backend.repositories.PhoneOtpRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class PhoneOtpService {

    private final Msg91Config msg91Config;
    private final PhoneOtpRepository otpRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    /* ================= SEND OTP ================= */

    public void sendOtp(String phone) {

        String url = UriComponentsBuilder
                .fromHttpUrl(msg91Config.getSendUrl())
                .queryParam("template_id", msg91Config.getTemplateId())
                .queryParam("mobile", "91" + phone)
                .queryParam("authkey", msg91Config.getAuthKey())
                .build()
                .toUriString();

        log.info("📲 Sending OTP via MSG91: {}", url);

        restTemplate.getForObject(url, String.class);

        otpRepository.save(
                PhoneOtp.builder()
                        .phone(phone)
                        .expiryTime(LocalDateTime.now().plusMinutes(5))
                        .verified(false)
                        .build()
        );
    }

    /* ================= VERIFY OTP ================= */

    public void verifyOtp(String phone, String otp) {

        PhoneOtp savedOtp = otpRepository
                .findTopByPhoneOrderByIdDesc(phone)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (savedOtp.isVerified()) {
            throw new RuntimeException("OTP already verified");
        }

        if (savedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("OTP expired");
        }

        String url = msg91Config.getVerifyUrl()
                + "?mobile=91" + phone
                + "&otp=" + otp
                + "&authkey=" + msg91Config.getAuthKey();

        restTemplate.getForObject(url, String.class);

        savedOtp.setVerified(true);
        otpRepository.save(savedOtp);
    }


    /* ================= CHECK PHONE VERIFIED ================= */

    public boolean isPhoneVerified(String phone) {
        return otpRepository
                .findTopByPhoneOrderByIdDesc(phone)
                .map(PhoneOtp::isVerified)
                .orElse(false);
    }

}

