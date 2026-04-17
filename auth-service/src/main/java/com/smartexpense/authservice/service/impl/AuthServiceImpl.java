package com.smartexpense.authservice.service.impl;

import com.smartexpense.authservice.dto.UserDto;
import com.smartexpense.authservice.entity.User;
import com.smartexpense.authservice.exception.CustomException;
import com.smartexpense.authservice.mapper.UserMapper;
import com.smartexpense.authservice.repository.UserRepository;
import com.smartexpense.authservice.service.AuthService;
import com.smartexpense.authservice.config.JwtUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public UserDto register(String username, String password, String role) {
        if (userRepository.findByUsername(username).isPresent()) {
            throw new CustomException("Username already exists");
        }
        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .role(role)
                .build();
        user = userRepository.save(user);
        log.info("User registered: {}", username);
        return userMapper.toDto(user);
    }

    @Override
    public String login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);
        if (userOpt.isEmpty() || !passwordEncoder.matches(password, userOpt.get().getPassword())) {
            throw new CustomException("Invalid username or password");
        }
        User user = userOpt.get();
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        log.info("User logged in: {}", username);
        return token;
    }
}
