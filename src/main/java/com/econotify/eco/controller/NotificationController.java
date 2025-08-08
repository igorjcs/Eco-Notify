package com.econotify.eco.controller;

import com.econotify.eco.config.SecurityConfig;
import com.econotify.eco.dto.NotificationDTO;
import com.econotify.eco.model.Notification;
import com.econotify.eco.model.User;
import com.econotify.eco.repository.UserRepository;
import com.econotify.eco.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@Tag(name= "Notification", description = "Controller de notificações")
@SecurityRequirement(name = SecurityConfig.SECURITY)
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Buscar notificações por usuário")
    public ResponseEntity<List<NotificationDTO>> getUsersNotifications(){
        return ResponseEntity.ok(notificationService.getUsersNotification());
    }

    @Operation(summary = "Setar notificação como lida")
    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable UUID id) {
        notificationService.markAsRead(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Deletar notificação")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotification(@PathVariable UUID id){
        notificationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    public ResponseEntity<Notification> getNotificationsForAuthenticatedUser(String email){

        return null;
    }

}
