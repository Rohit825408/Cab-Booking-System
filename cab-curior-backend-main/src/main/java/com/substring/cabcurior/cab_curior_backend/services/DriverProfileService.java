package com.substring.cabcurior.cab_curior_backend.services;

import com.substring.cabcurior.cab_curior_backend.dtos.DriverProfileDto;
import com.substring.cabcurior.cab_curior_backend.entities.DriverProfile;

public interface DriverProfileService {
    DriverProfile createOrUpdateProfile(DriverProfileDto dto);
    DriverProfile getMyProfile();
}
