package com.substring.cabcurior.cab_curior_backend.dtos;

//import com.substring.cabcurior.cab_curior_backend.entities.Provider;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private Long id;
    private String email;
    private String password;
    private String name;
    private String dob;
    private String pronoun;

    private String gender;
    private String image;
    private boolean enable = true;
   // private Provider provider = Provider.LOCAL;
    private Instant createAt = Instant.now();
    private Instant updateAt = Instant.now();
    private Set<RoleDto> roles = new HashSet<>();
    private String phone;
    private String phoneNumber;
}
