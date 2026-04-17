package com.smartexpense.userservice.service.impl;

import com.smartexpense.userservice.dto.UserDto;
import com.smartexpense.userservice.entity.User;
import com.smartexpense.userservice.exception.CustomException;
import com.smartexpense.userservice.mapper.UserMapper;
import com.smartexpense.userservice.repository.UserRepository;
import com.smartexpense.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new CustomException("User not found"));
        return userMapper.toDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
        if (userRepository.findByUsername(userDto.getUsername()).isPresent()) {
            throw new CustomException("Username already exists");
        }
        User user = userMapper.toEntity(userDto);
        user = userRepository.save(user);
        log.info("User created: {}", user.getUsername());
        return userMapper.toDto(user);
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new CustomException("User not found");
        }
        userRepository.deleteById(id);
        log.info("User deleted: {}", id);
    }
}
