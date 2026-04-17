package com.smartexpense.userservice.service;

import com.smartexpense.userservice.dto.UserDto;
import java.util.List;

public interface UserService {
    UserDto getUserByUsername(String username);
    List<UserDto> getAllUsers();
    UserDto createUser(UserDto userDto);
    void deleteUser(Long id);
}
