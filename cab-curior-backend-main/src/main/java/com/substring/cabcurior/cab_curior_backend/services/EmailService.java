//package com.substring.cabcurior.cab_curior_backend.services;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.mail.javamail.MimeMessageHelper;
//import org.springframework.scheduling.annotation.Async;
//import org.springframework.stereotype.Service;
//
//import jakarta.mail.MessagingException;
//import jakarta.mail.internet.MimeMessage;
//
//@Service
//@Slf4j
//public class EmailService {
//
//    private final JavaMailSender mailSender;
//
//    public EmailService(JavaMailSender mailSender) {
//        this.mailSender = mailSender;
//    }
//
//    @Async
//    public void sendEmail(String to, String subject, String body, String cc) {
//
//        try {
//            MimeMessage message = mailSender.createMimeMessage();
//            MimeMessageHelper helper =
//                    new MimeMessageHelper(message, true, "UTF-8");
//
//            helper.setTo(to);
//            helper.setSubject(subject);
//            helper.setText(body, true); // HTML email
//
//            if (cc != null && !cc.isBlank()) {
//                helper.setCc(cc);
//            }
//
//            mailSender.send(message);
//            log.info("Email sent successfully to {}", to);
//
//        } catch (MessagingException e) {
//            log.error("Failed to send email to {}", to, e);
//        }
//    }
//}
