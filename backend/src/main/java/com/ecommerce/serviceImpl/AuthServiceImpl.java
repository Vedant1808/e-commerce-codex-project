package com.ecommerce.serviceImpl;

import com.ecommerce.dto.*;
import com.ecommerce.entity.*;
import com.ecommerce.exception.BadRequestException;
import com.ecommerce.repository.*;
import com.ecommerce.security.JwtUtil;
import com.ecommerce.service.AuthService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) throw new BadRequestException("Email already exists");
        Role userRole = roleRepository.findByName(RoleType.USER)
            .orElseGet(() -> roleRepository.save(Role.builder().name(RoleType.USER).build()));
        User user = User.builder().fullName(request.getFullName()).email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword())).roles(Set.of(userRole)).build();
        userRepository.save(user);
        return new AuthResponse(jwtUtil.generateToken(user.getEmail()), "Registered successfully");
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new BadRequestException("Invalid credentials"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) throw new BadRequestException("Invalid credentials");
        return new AuthResponse(jwtUtil.generateToken(user.getEmail()), "Login successful");
    }
}
