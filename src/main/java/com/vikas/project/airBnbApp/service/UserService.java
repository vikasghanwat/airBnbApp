package com.vikas.project.airBnbApp.service;

import com.vikas.project.airBnbApp.dto.ProfileUpdateRequestDto;
import com.vikas.project.airBnbApp.dto.UserDto;
import com.vikas.project.airBnbApp.entity.User;

public interface UserService {

    User getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();

}
