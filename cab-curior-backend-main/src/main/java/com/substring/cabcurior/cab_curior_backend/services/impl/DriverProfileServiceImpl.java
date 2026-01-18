package com.substring.cabcurior.cab_curior_backend.services.impl;

import com.substring.cabcurior.cab_curior_backend.dtos.DriverProfileDto;
import com.substring.cabcurior.cab_curior_backend.entities.DriverProfile;
import com.substring.cabcurior.cab_curior_backend.entities.User;
import com.substring.cabcurior.cab_curior_backend.exception.ResourseNotFoundException;
import com.substring.cabcurior.cab_curior_backend.repositories.DriverProfileRepository;
import com.substring.cabcurior.cab_curior_backend.services.DriverProfileService;
import com.substring.cabcurior.cab_curior_backend.util.SecurityUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class DriverProfileServiceImpl implements DriverProfileService {

    private final DriverProfileRepository repository;

    @Override
    public DriverProfile createOrUpdateProfile(DriverProfileDto dto) {
        User user = SecurityUtil.getCurrentUser();
        DriverProfile profile = repository.findByUser(user).orElse(new DriverProfile());
        profile.setUser(user);
        profile.setDrivingExperience(dto.getDrivingExperience());
        profile.setLicenseNumber(dto.getLicenseNumber());
        return repository.save(profile);
    }

    @Override
    public DriverProfile getMyProfile() {

        return repository.findByUser(SecurityUtil.getCurrentUser()).orElseThrow(()-> new ResourseNotFoundException("profile not find"));
    }
}
