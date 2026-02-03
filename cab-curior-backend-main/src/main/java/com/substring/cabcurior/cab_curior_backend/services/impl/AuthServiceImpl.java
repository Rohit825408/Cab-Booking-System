package com.substring.cabcurior.cab_curior_backend.services.impl;
import com.substring.cabcurior.cab_curior_backend.dtos.LoginRequest;
import com.substring.cabcurior.cab_curior_backend.dtos.LoginResponse;
import com.substring.cabcurior.cab_curior_backend.dtos.UserDto;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.PasswordResetOtpRepository;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.security.JwtService;
import com.substring.cabcurior.cab_curior_backend.services.AuthService;
import com.substring.cabcurior.cab_curior_backend.services.EmailService;
import com.substring.cabcurior.cab_curior_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@AllArgsConstructor

public class AuthServiceImpl implements AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;   // ✅ keep only this
    private final UserRepository userRepository;
    private final PasswordResetOtpRepository otpRepository;
   private final EmailService emailService;
    private final ModelMapper modelMapper;

@Override
public UserDto registerUser(UserDto userDto) {

    userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));

    String verificationToken = UUID.randomUUID().toString();

    User user = modelMapper.map(userDto, User.class);
    user.setEmailVerified(false);
    user.setEmailVerificationToken(verificationToken);

    User savedUser = userRepository.save(user);

    String verifyLink =
            "http://localhost:8080/api/v2/auth/verify-email?token=" + verificationToken;

    emailService.sendVerificationEmail(
            savedUser.getEmail(),
            verifyLink
    );

    return modelMapper.map(savedUser, UserDto.class);


    // otp code



//        User user = userRepository.findByPhoneNumber(userDto.getPhoneNumber())
//                .orElseThrow(() -> new RuntimeException("Phone not verified"));
//
//        if (!user.isPhoneVerified()) {
//            throw new RuntimeException("Please verify phone number via OTP");
//        }
//
//        user.setName(userDto.getName());
//        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
//        user.setEmail(userDto.getEmail());
//
//        User savedUser = userRepository.save(user);
//
//        return modelMapper.map(savedUser, UserDto.class);
    }




    @Override
    public void resendVerificationEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.isEmailVerified()) {
            throw new RuntimeException("Email already verified");
        }

        // 🔥 Generate new token
        String newToken = UUID.randomUUID().toString();
        user.setEmailVerificationToken(newToken);
        userRepository.save(user);

        String verifyLink =
                "http://localhost:8080/api/v2/auth/verify-email?token=" + newToken;

        emailService.sendVerificationEmail(user.getEmail(), verifyLink);
    }



    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourseNotFoundException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResourseNotFoundException("Invalid email or password");
        }
//        if (!user.isEmailVerified()) {
//            throw new RuntimeException("Please verify your email");
//        }

        // ✅ Generate JWT  commented
        String token = jwtService.generateToken(user.getEmail());

        // ✅ Correct mapping
        UserDto userDto = modelMapper.map(user, UserDto.class);

        return new LoginResponse(token, userDto);
    }

    @Override
    public void sendForgotPasswordOtp(String email) {
    User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not find"));

    //generate 6 digit otp
        String otp = String.valueOf(100000 + new SecureRandom().nextInt(900000));

        user.setResetOtp(passwordEncoder.encode(otp));
        user.setResetOtpExpiry(LocalDateTime.now().plusMinutes(10));

        userRepository.save(user);

        emailService.sendForgotPasswordOtpEmail(email,otp);

    }

    @Override
    public void resetPasswordWithOtp(String email, String otp, String newPassword) {

    User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));

    if (user.getResetOtpExpiry().isBefore(LocalDateTime.now())){
        throw new RuntimeException("OTP expired");

    }
    if (!passwordEncoder.matches(otp,user.getResetOtp())){
        throw new RuntimeException("Invalid OTP");

    }
    user.setPassword(passwordEncoder.encode(newPassword));

    //clear otp
        user.setResetOtp(null);
        user.setResetOtpExpiry(null);

        userRepository.save(user);

    }

@Override
public void verifyEmail(String token) {

    User user = userRepository.findByEmailVerificationToken(token)
            .orElseThrow(() -> new RuntimeException("Invalid or expired token"));

    user.setEmailVerified(true);              // 🔥 NEW
    user.setEmailVerificationToken(null);     // 🔥 NEW

    userRepository.save(user);
}



}
