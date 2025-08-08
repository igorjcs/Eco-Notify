package com.econotify.eco;

import com.econotify.eco.model.User;
import com.econotify.eco.model.enums.Role;
import com.econotify.eco.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.sql.SQLOutput;
import java.util.List;

@SpringBootApplication
public class EcoApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcoApplication.class, args);
	}

	@Bean
	CommandLineRunner initAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			String adminEmail = "igor@igor.com.br";
			if (userRepository.findByEmailIgnoreCase(adminEmail).isEmpty()) {
				User admin = new User();
				admin.setName("Admin");
				admin.setEmail(adminEmail);
				admin.setPassword(passwordEncoder.encode("123"));
				admin.setRole(Role.ROLE_ADMIN);
                admin.setInterests(List.of("Java", "Esporte Clube Bahia"));
				userRepository.save(admin);
				System.out.println("Usuário ADMIN criado.");
			}
		};
	}

}
