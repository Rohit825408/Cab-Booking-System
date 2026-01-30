package com.substring.cabcurior.cab_curior_backend.services;

import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendVerificationEmail(String to, String verificationLink) {

        log.info("📧 Sending verification email to {}", to);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Verify your email - CabCurior");
        message.setText(
                "Welcome to CabCurior!\n\n" +
                        "Please verify your email using the link below:\n" +
                        verificationLink + "\n\n" +
                        "If you did not create this account, ignore this email."
        );

        message.setFrom("rohitkrrana33@gmail.com");

        mailSender.send(message);

        log.info("✅ Verification email sent successfully to {}", to);
    }

    @Async
    public void sendHtmlEmail(String to, String subject, String htmlBody) {

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true); // 🔥 true = HTML
            helper.setFrom("rohitkrrana33@gmail.com");

            mailSender.send(mimeMessage);

            log.info("✅ HTML email sent to {}", to);

        } catch (Exception e) {
            log.error("❌ Failed to send HTML email", e);
        }
    }

    public void sendForgotPasswordOtpEmail(String to ,String otp){
        String htmlBody=
                "<h2>Password Reset OTP</h2>" +
                        "<p>Your OTP is:</p>" +
                        "<h1>" + otp + "</h1>" +
                        "<p>Valid for 10 minutes.</p>";

        sendHtmlEmail(to,"Your Password Reset OTP", htmlBody);

    }
}
