package com.aegis.auth.service;

import com.aegis.auth.entity.User;
import com.aegis.auth.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public Map<String, Object> register(User user) {
        if (user == null || isBlank(user.getUsername()) || isBlank(user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "username and password are required");
        }
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists: " + user.getUsername());
        }

        user.setId(null);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(isBlank(user.getRole()) ? "DISPATCHER" : user.getRole().toUpperCase());
        User saved = userRepository.save(user);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("message", "User registered successfully");
        result.put("id", saved.getId());
        result.put("username", saved.getUsername());
        result.put("email", saved.getEmail());
        result.put("role", saved.getRole());
        return result;
    }

    public Map<String, Object> login(String username, String password) {
        if (isBlank(username) || isBlank(password)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "username and password are required");
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        if (user.getPassword() == null || !passwordEncoder.matches(password, user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        String role = isBlank(user.getRole()) ? "DISPATCHER" : user.getRole();
        String token = jwtService.generateToken(user.getUsername(), role);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("token", token);
        result.put("type", "Bearer");
        result.put("username", user.getUsername());
        result.put("role", role);
        result.put("expiresInMs", jwtService.getExpiration());
        return result;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
