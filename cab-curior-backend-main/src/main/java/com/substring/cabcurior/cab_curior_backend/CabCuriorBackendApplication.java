package com.substring.cabcurior.cab_curior_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;


@SpringBootApplication
@EnableAsync
public class CabCuriorBackendApplication {
    public static void main(String[] args) {

        SpringApplication.run(CabCuriorBackendApplication.class, args);
	}

}
