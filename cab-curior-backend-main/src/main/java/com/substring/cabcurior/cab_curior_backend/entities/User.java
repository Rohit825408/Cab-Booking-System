package com.substring.cabcurior.cab_curior_backend.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.substring.cabcurior.cab_curior_backend.enums.DocumentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long id;
    @Column(name = "user_name",length = 500)
    private String name;
    @Column(name = "user_email",unique = true,length = 300)
    private String email;
    @Column(name="reset_otp")
    private String resetOtp;
    @Column(name ="reset_otp_expiry")
    private LocalDateTime resetOtpExpiry;
    @Column(name ="dob")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;
    @Column(name ="pronoun")
    private String pronoun;

    private String password;

    private boolean enable=true;
    private  Instant createAt = Instant.now();
    private Instant updateAt = Instant.now();

    private String gender;
    private String address;
    private String image;
    @Column(nullable = false)
    private boolean emailVerified = false;


    @Column
    private String emailVerificationToken;

    @Column(unique = true, nullable = false)
    private String phone;

    @Column(nullable = false)
    private boolean phoneVerified = false;

    @Column(name = "profile_image_url")
    private String profileImageUrl;

    private boolean profileCompleted;

    @Column(name = "phone_number")
    private String phoneNumber;

//    @Enumerated(EnumType.STRING)
//    private Provider provider = Provider.LOCAL;


    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",joinColumns = @JoinColumn(name = "user_id"),inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();

    @PrePersist
    protected void onCreate(){
        Instant now=Instant.now();
        if (createAt==null) createAt=now;
        updateAt = now;
    }

    @PreUpdate
    protected void onUpdate(){
        updateAt =Instant.now();
    }

    @OneToMany(mappedBy = "driver", cascade = CascadeType.PERSIST)
    private List<Ride> rides;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return roles
                .stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .toList();

    }


    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enable;
    }

    @Override
    public String getPassword(){
        return this.password;
    }
}
