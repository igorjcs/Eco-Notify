package com.econotify.eco.controller;

import com.econotify.eco.config.SecurityConfig;
import com.econotify.eco.dto.AuthRequestDTO;
import com.econotify.eco.dto.AuthResponseDTO;
import com.econotify.eco.dto.RegisterRequestDTO;
import com.econotify.eco.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
@Tag(name= "Authentication", description = "Controller de login/registro")
@SecurityRequirement(name = SecurityConfig.SECURITY)
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(summary = "Fazer login")
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login (@RequestBody AuthRequestDTO request){
        return ResponseEntity.ok(authService.login(request));
    }

    @Operation(summary = "Registrar user")
    @PostMapping("/register")
    public ResponseEntity<?> register (@RequestBody RegisterRequestDTO request){
        return ResponseEntity.ok(authService.register(request));
    }

}
