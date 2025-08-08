package com.econotify.eco.service;

import com.econotify.eco.dto.AuthRequestDTO;
import com.econotify.eco.dto.AuthResponseDTO;
import com.econotify.eco.dto.RegisterRequestDTO;
import com.econotify.eco.model.User;
import com.econotify.eco.model.enums.Role;
import com.econotify.eco.repository.UserRepository;
import com.econotify.eco.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Autowired
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponseDTO login(AuthRequestDTO authRequest) {
        var user = userRepository.findByEmailIgnoreCase(authRequest.email())
                .orElseThrow(() -> new BadCredentialsException("E-mail ou senha inválidos."));

        boolean passwordMatches = passwordEncoder.matches(authRequest.password(), user.getPassword());
        if (!passwordMatches) {
            throw new BadCredentialsException("E-mail ou senha inválidos.");
        }

        String token = jwtService.generateToken(user);
        return new AuthResponseDTO(token);
    }

    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO request) {
        if (userRepository.findByEmailIgnoreCase(request.email()).isPresent()) {
            throw new BadCredentialsException("E-mail já cadastrado.");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário criado.");
    }
}
