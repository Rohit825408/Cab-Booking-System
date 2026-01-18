package com.substring.cabcurior.cab_curior_backend.controllers;

import com.substring.cabcurior.cab_curior_backend.dtos.UserDto;
import com.substring.cabcurior.cab_curior_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) throws IllegalAccessException {


     return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDto));

    }
    // get all user api
    @GetMapping
    public ResponseEntity<Iterable<UserDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUser());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto>getUserByEmail(@PathVariable String email){
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    //delete user
    //api/users/{userId}
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable("userId") String userId){
        userService.deleteUser((userId));
    }

    //update user
    //api/users/{userId}
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto>updateUser(@RequestBody UserDto userDto,@PathVariable("userId") String userId){
        return ResponseEntity.ok(userService.updateUser(userDto,userId));
    }

    //get user by id
    //api/users/{userId}
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto>getByUserId(@PathVariable("userId") String userId){
//        try {
            return ResponseEntity.ok(userService.getUserById(userId));
//        }catch (Exception e){
//            return ResponseEntity.ok(new UserDto());
//        }
    }

}


