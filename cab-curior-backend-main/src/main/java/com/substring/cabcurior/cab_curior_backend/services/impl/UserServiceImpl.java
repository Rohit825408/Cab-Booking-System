package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.UserDto;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.UserRepository;
import com.substring.cabcurior.cab_curior_backend.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;


    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) throws IllegalAccessException {


        if (userDto.getEmail() == null || userDto.getEmail().isBlank()) {
            throw new IllegalAccessException("Email is required");
        }

        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new IllegalAccessException("Email already exists");
        }

        User user = modelMapper.map(userDto, User.class);

        // 🔥 IMPORTANT: FORCE SET DOB (ModelMapper fix)
        user.setDob(LocalDate.parse(userDto.getDob()));
        user.setPronoun(userDto.getPronoun());





        user.setCreateAt(Instant.now());
        user.setUpdateAt(Instant.now());


        User savedUser = userRepository.save(user);

        // ✅ ENTITY → DTO
        return modelMapper.map(savedUser, UserDto.class);
    }

    // ================= GET USER BY EMAIL =================
    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourseNotFoundException("User not found with given email"));
        return modelMapper.map(user, UserDto.class);
    }

    // ================= UPDATE USER =================
    @Override
    public UserDto updateUser(UserDto userDto, String userId) {

        User existingUser = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourseNotFoundException("User not found with given id"));

        if (userDto.getName() != null)
            existingUser.setName(userDto.getName());

        if (userDto.getImage() != null)
            existingUser.setImage(userDto.getImage());

        if (userDto.getDob() != null)
            existingUser.setDob(LocalDate.parse(userDto.getDob()));

        if (userDto.getPronoun() != null)
            existingUser.setPronoun(userDto.getPronoun());


        if (userDto.getPassword() != null)
            existingUser.setPassword(userDto.getPassword());

        existingUser.setEnable(userDto.isEnable());
        existingUser.setUpdateAt(Instant.now());

        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser, UserDto.class);
    }

    // ================= DELETE USER =================
    @Override
    public void deleteUser(String userId) {
        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourseNotFoundException("User not found with given id"));
        userRepository.delete(user);
    }

    // ================= GET USER BY ID =================
    @Override
    public UserDto getUserById(String userId) {
        User user = userRepository.findById(Long.valueOf(userId))
                .orElseThrow(() ->
                        new ResourseNotFoundException("User not found with given id"));
        return modelMapper.map(user, UserDto.class);
    }

    // ================= GET ALL USERS =================
    @Override
    public Iterable<UserDto> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }

    @Override
    public UserDto getUserDto(UserDto user) {
        return null;
    }
}
