package com.substring.cabcurior.cab_curior_backend.repositories;

import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.entities.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile,Long> {

    Optional<UserProfile> findByUser(User user);
}
