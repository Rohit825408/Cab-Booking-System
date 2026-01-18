package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.UserDto;

public interface UserService {
    UserDto createUser(UserDto userDto) throws IllegalAccessException;

    //get user by email
    UserDto getUserByEmail(String email);

    //update user
    UserDto updateUser(UserDto userDto, String userId);

    //delete user
    void deleteUser(String UserId);

    //get user by id
    UserDto getUserById(String userId);

    //get all user
    Iterable<UserDto>getAllUser();

    UserDto getUserDto(UserDto user);
}
