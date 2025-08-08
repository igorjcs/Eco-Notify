package com.econotify.eco.dto;

import com.econotify.eco.model.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RegisterRequestDTO(String name, @Email @NotBlank String email, String password) {
}
