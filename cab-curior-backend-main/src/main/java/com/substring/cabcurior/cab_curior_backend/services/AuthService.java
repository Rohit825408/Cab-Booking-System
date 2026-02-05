package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.LoginRequest;
import com.substring.cabcurior.cab_curior_backend.dtos.LoginResponse;
import com.substring.cabcurior.cab_curior_backend.dtos.UserDto;

public interface AuthService {
    UserDto registerUser(UserDto userDto) throws IllegalAccessException;

    LoginResponse login(LoginRequest request);

    void sendForgotPasswordOtp(String email);
    void resetPasswordWithOtp(String email,String otp, String newPassword);


//    void forgetPassword(String email);
//    void resetPasswordWithOtp(String email,String opt,String newPassword);

    void verifyEmail(String token);
    void resendVerificationEmail(String email);


}

