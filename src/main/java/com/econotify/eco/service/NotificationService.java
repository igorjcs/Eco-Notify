package com.econotify.eco.service;

import com.econotify.eco.dto.NotificationDTO;
import com.econotify.eco.model.News;
import com.econotify.eco.model.Notification;
import com.econotify.eco.model.User;
import com.econotify.eco.repository.NotificationRepository;
import com.econotify.eco.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class NotificationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    public List<NotificationDTO> getUsersNotification(){

            String email = SecurityContextHolder.getContext().getAuthentication().getName();

            User user = userRepository.findByEmailIgnoreCase(email)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o email: " + email));

            List<NotificationDTO> dtoList = findByUser(user);
            System.out.println("Quantidade de notificações encontradas: " + dtoList.size());
            dtoList.forEach(dto -> System.out.println("Notificação: " + dto));

            return dtoList;

    }

    public void notifyUsersByInterests(News news){
            List<User> users = userRepository.findAll();

            for (User user : users) {
                List<String> interests = user.getInterests();

                boolean HaveInterests = news.getTags().stream()
                        .anyMatch(interests::contains);

                if (HaveInterests) {
                    Notification notification = new Notification();
                    notification.setUser(user);
                    notification.setNews(news);
                    notification.setLocalDateTime(LocalDateTime.now());
                    notification.setRead(false);

                    notificationRepository.save(notification);
                }
            }
    }

    public void markAsRead(UUID notificationId){
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow( () -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Notificação não encontrada"));
        notification.setRead(true);
        notificationRepository.save(notification);
    }

    public void delete(UUID notificationId){
        if (!notificationRepository.existsById(notificationId)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Notificação não encontrada");
        }
        notificationRepository.deleteById(notificationId);
    }

    public List<NotificationDTO> findByUser(User user) {
        return notificationRepository.findByUserId(user.getId()).stream()
                .map(NotificationDTO::from)
                .toList();
    }

}
