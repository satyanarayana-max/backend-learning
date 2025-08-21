package com.college.learningplatform.service;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.college.learningplatform.dto.AuthRequestDTO;
import com.college.learningplatform.dto.AuthResponseDTO;
import com.college.learningplatform.dto.RegisterUserDTO;
import com.college.learningplatform.entity.Role;
import com.college.learningplatform.entity.User;
import com.college.learningplatform.entity.VerificationToken;
import com.college.learningplatform.repository.RoleRepository;
import com.college.learningplatform.repository.UserRepository;
import com.college.learningplatform.repository.VerificationTokenRepository;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private VerificationTokenRepository tokenRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private EmailService emailService;

    @Transactional
    public void registerUser(RegisterUserDTO dto) {
        if (userRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEnabled(false);
        Role role = roleRepository.findByName("ROLE_STUDENT").orElseGet(() -> {
            Role r = new Role();
            r.setName("ROLE_STUDENT");
            return roleRepository.save(r);
        });
        user.getRoles().add(role);
        userRepository.save(user);
        String token = UUID.randomUUID().toString();
        VerificationToken verificationToken = new VerificationToken();
        verificationToken.setToken(token);
        verificationToken.setUser(user);
        verificationToken.setExpiryDate(new Date(System.currentTimeMillis() + 24*60*60*1000));
        tokenRepository.save(verificationToken);
        emailService.sendVerificationEmail(user.getEmail(), token);
    }

    public void verifyEmail(String token) {
        VerificationToken verificationToken = tokenRepository.findByToken(token)
            .orElseThrow(() -> new RuntimeException("Invalid token"));
        User user = verificationToken.getUser();
        user.setEnabled(true);
        userRepository.save(user);
        tokenRepository.delete(verificationToken);
    }

    @Autowired
    private com.college.learningplatform.security.JwtTokenUtil jwtTokenUtil;
    @Autowired
    private org.springframework.security.authentication.AuthenticationManager authenticationManager;

    public AuthResponseDTO login(AuthRequestDTO dto) {
        org.springframework.security.authentication.UsernamePasswordAuthenticationToken authToken =
                new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword());
        authenticationManager.authenticate(authToken);

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Extract roles as a list of strings
        List<String> roles = user.getRoles().stream()
                .map(Role::getName)
                .collect(Collectors.toList());

        String token = jwtTokenUtil.generateToken(dto.getEmail(), roles);
        return new AuthResponseDTO(token, "Login successful");
    }
}
