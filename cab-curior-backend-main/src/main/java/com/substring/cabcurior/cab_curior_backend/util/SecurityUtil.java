package com.substring.cabcurior.cab_curior_backend.util;

import com.substring.cabcurior.cab_curior_backend.entities.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {
        public static User getCurrentUser(){
        return (User) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();

    }
}
