package com.econotify.eco.service;

import com.econotify.eco.dto.UserRequestDTO;
import com.econotify.eco.dto.UserResponseDTO;
import com.econotify.eco.model.User;
import com.econotify.eco.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService (UserRepository repository, PasswordEncoder passwordEncoder){
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO create(UserRequestDTO dto){
        User user = new User();
        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setInterests(dto.interests());
        user.setPassword(passwordEncoder.encode(dto.password()));

        User saved = repository.save(user);
        return new UserResponseDTO(saved.getId(), saved.getName(), saved.getEmail(), saved.getInterests());
    }

    public List<UserResponseDTO> findAll(){
        return repository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getInterests()))
                .collect(Collectors.toList());
    }

    public UserResponseDTO findById(UUID id){
        return repository.findById(id)
                .map(user -> new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getInterests()))
                .orElse(null);
    }

    public UserResponseDTO update(UUID id, UserRequestDTO dto){
        return repository.findById(id)
                .map(existing -> {
                    existing.setName(dto.name());
                    existing.setEmail(dto.email());
                    existing.setInterests(dto.interests());

                    User updated = repository.save(existing);

                    return new UserResponseDTO(updated.getId(), updated.getName(), updated.getEmail(), updated.getInterests());
                })
                .orElse(null);
    }

    public boolean delete(UUID id){
        return repository.findById(id)
                .map(existing -> {
                    repository.delete(existing);
                    return true;
                })
                .orElse(false);
    }
}
