package com.substring.cabcurior.cab_curior_backend.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
@Getter
public class Msg91Config {

    @Value("${msg91.authkey}")
    private String authKey;

    @Value("${msg91.template_id}")
    private String templateId;

    @Value("${msg91.url.send}")
    private String sendUrl;

    @Value("${msg91.url.verify}")
    private String verifyUrl;

    @Value("${msg91.url.resend}")
    private String resendUrl;
}
