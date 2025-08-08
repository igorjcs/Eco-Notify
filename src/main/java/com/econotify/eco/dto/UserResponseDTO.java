package com.econotify.eco.dto;

import java.util.List;
import java.util.UUID;

public record UserResponseDTO(UUID id, String name, String email, List<String> interests) {
}
