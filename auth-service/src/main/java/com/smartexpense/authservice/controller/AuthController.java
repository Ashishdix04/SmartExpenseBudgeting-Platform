package com.smartexpense.authservice.controller;

import com.smartexpense.authservice.dto.UserDto;
import com.smartexpense.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestParam @NotBlank String username,
                                            @RequestParam @NotBlank String password,
                                            @RequestParam(defaultValue = "USER") String role) {
        UserDto user = authService.register(username, password, role);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam @NotBlank String username,
                                        @RequestParam @NotBlank String password) {
        String token = authService.login(username, password);
        return ResponseEntity.ok(token);
    }
}
