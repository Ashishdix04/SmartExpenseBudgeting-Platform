package com.smartexpense.authservice.service;

import com.smartexpense.authservice.dto.UserDto;

public interface AuthService {
    UserDto register(String username, String password, String role);
    String login(String username, String password);
}
