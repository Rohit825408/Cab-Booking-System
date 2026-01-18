package com.substring.cabcurior.cab_curior_backend.services.impl;

//import com.substring.cabcurior.cab_curior_backend.dtos.AsyncTask;
import com.substring.cabcurior.cab_curior_backend.dtos.AsyncTask;
import com.substring.cabcurior.cab_curior_backend.dtos.LoginRequest;
import com.substring.cabcurior.cab_curior_backend.dtos.LoginResponse;
import com.substring.cabcurior.cab_curior_backend.dtos.UserDto;
import com.substring.cabcurior.cab_curior_backend.entities.PasswordResetOtp;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.PasswordResetOtpRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.security.JwtService;
import com.substring.cabcurior.cab_curior_backend.services.AuthService;
//import com.substring.cabcurior.cab_curior_backend.services.EmailService;
import com.substring.cabcurior.cab_curior_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@AllArgsConstructor

public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;   // ✅ keep only this
    private final UserRepository userRepository;
    private final PasswordResetOtpRepository otpRepository;
//    private final EmailService emailService;
    private final ModelMapper modelMapper;

    @Autowired
    AsyncTask asyncTask;

    @Override
    public UserDto registerUser(UserDto userDto) throws IllegalAccessException {
        System.out.println("DOB RECEIVED=" +userDto.getDob());
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userService.createUser(userDto);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourseNotFoundException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResourseNotFoundException("Invalid email or password");
        }

        // ✅ Generate JWT
        String token = jwtService.generateToken(user.getEmail());

        // ✅ Correct mapping
        UserDto userDto = modelMapper.map(user, UserDto.class);

        return new LoginResponse(token, userDto);
    }

    @Override
    public void forgetPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourseNotFoundException("User not found"));

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        PasswordResetOtp resetOtp = PasswordResetOtp.builder()
                .email(email)
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();
        otpRepository.save(resetOtp);
       asyncTask.sendEmail(email , "Forget password" , "Hi I am doing forget password "+otp , null);

//        emailService.sendOtpEmail(email, otp);
    }

    @Override
    public void resetPasswordWithOtp(String email, String otp, String newPassword) {

        PasswordResetOtp resetOtp = otpRepository
                .findByEmailAndOtp(email, otp)
                .orElseThrow(() -> new ResourseNotFoundException("Invalid OTP"));

        if (resetOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new ResourseNotFoundException("OTP Expired");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourseNotFoundException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);

//        otpRepository.delete(resetOtp);
    }
}
