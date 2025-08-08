package com.econotify.eco.controller;

import com.econotify.eco.config.SecurityConfig;
import com.econotify.eco.dto.UserRequestDTO;
import com.econotify.eco.dto.UserResponseDTO;
import com.econotify.eco.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@Tag(name= "Users", description = "Controller dos users")
@SecurityRequirement(name = SecurityConfig.SECURITY)
public class UserController {

    private final UserService service;

    public UserController (UserService service){
        this.service = service;
    }


    @Operation(summary = "Listar tudo")
    @GetMapping
    public List<UserResponseDTO> userList(){
        return service.findAll();
    }

    @Operation(summary = "Listar por ID")
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getById(@PathVariable UUID id){
        UserResponseDTO response = service.findById(id);
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Atualizar user")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable UUID id, @RequestBody @Valid UserRequestDTO updateUser){
        UserResponseDTO response = service.update(id, updateUser);
        return response != null ? ResponseEntity.ok(response) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "Deletar User")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable UUID id){
        boolean deleted = service.delete(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

}
