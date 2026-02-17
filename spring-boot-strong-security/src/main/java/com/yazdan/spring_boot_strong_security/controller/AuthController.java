package com.yazdan.spring_boot_strong_security.controller;


import com.yazdan.spring_boot_strong_security.dto.AuthRequest;
import com.yazdan.spring_boot_strong_security.dto.AuthResponse;
import com.yazdan.spring_boot_strong_security.entity.User;
import com.yazdan.spring_boot_strong_security.enums.Role;
import com.yazdan.spring_boot_strong_security.repository.UserRepository;
import com.yazdan.spring_boot_strong_security.service.JwtService;
import io.jsonwebtoken.JwtHandler;
import io.jsonwebtoken.JwtParser;
import lombok.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private JwtParser jwtHandler;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(Role.USER)) // Default role
                .build();

        userRepository.save(user);

        return "User registered";
    }


    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        String token =
                jwtUtils.generateAccessToken(request.getUsername());

        List<String> roles = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.replace("ROLE_", ""))
                .collect(Collectors.toList());

        return new AuthResponse(
                token,
                request.getUsername(),
                roles
        );
    }


}


