package com.econotify.eco.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.util.List;


public record UserRequestDTO (String name, @Email @NotNull String email, List<String> interests, String password) {

}
