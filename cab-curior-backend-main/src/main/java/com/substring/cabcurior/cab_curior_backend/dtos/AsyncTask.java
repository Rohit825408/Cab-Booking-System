package com.substring.cabcurior.cab_curior_backend.dtos;


import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import java.util.Date;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@Component
@Slf4j
public class AsyncTask {

    private static final Integer RETRY_COUNT = 3;

    static final String FROM = "rohitkrrana33@gmail.com";

    static final String MAIL_PASSWORD = "zfrvkaiuqpmawwqe";
    static final String FROMNAME = "testing";

    static final String host = "smtp.gmail.com";

    static final int PORT = 587;

    static final String EMAIL = "EMAIL";


    @Async
    public void sendEmail(String emailrecipients, String emailSubject, String emailBody,  String cc) {
        trySendingEmail(emailrecipients, emailSubject, emailBody, cc);
    }

    @Async
    public Boolean trySendingEmail(String emailRecipients, String emailSubject, String emailBody, String cc) {
        if (StringUtils.isEmpty(emailRecipients)) {
            log.info("EMAIL ADDRESS NULL OR INVALID , {}", emailRecipients);
            return false;
        }
        log.debug("Original email recipients: {},  {}", emailRecipients);
        if (emailRecipients == null) {
            return false;
        }

        try {
            Future<Boolean> emailTaskFuture = sendMailFromGmail(emailRecipients, emailSubject, emailBody, cc);
            boolean isEmailSent = emailTaskFuture.get();

            if (isEmailSent) {
                return true;
            } else {
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
        }

        return false;
    }

    public Future<Boolean> sendMailFromGmail(String emailRecipients, String emailSubject, String emailBody, String cc) {

        final String username = FROM;
        final String password = MAIL_PASSWORD;
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.port", PORT);
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.protocols", "TLSv1.2");
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });
        try {
            MimeMessage msg = new MimeMessage(session);
            msg.addHeader("Content-type", "text/HTML; charset=UTF-8");
            msg.addHeader("format", "flowed");
            msg.addHeader("Content-Transfer-Encoding", "8bit");
            msg.setFrom(new InternetAddress(FROM, FROMNAME));
            msg.setReplyTo(InternetAddress.parse(emailRecipients, false));
            msg.setSubject(emailSubject);
            if (!StringUtils.isEmpty(cc))
                msg.addRecipients(Message.RecipientType.BCC, InternetAddress.parse(cc));
            msg.setContent(emailBody, "text/html");
            msg.setSentDate(new Date());
            MimeBodyPart messageBodyPart = new MimeBodyPart();
            messageBodyPart.setText(emailBody, "utf-8", "html");

            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailRecipients, false));
            Transport transport = session.getTransport();
            transport.send(msg);
            log.info("Email Sent Successfully");
            return new AsyncResult<>(true);
        } catch (Exception e) {
            return new AsyncResult<>(false);
        }

    }



}
