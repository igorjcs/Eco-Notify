package com.econotify.eco.dto;

import com.econotify.eco.model.News;
import com.econotify.eco.model.Notification;

import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationDTO(UUID id, LocalDateTime localDateTime, boolean read, NewsDTO news) {

    public static NotificationDTO from(Notification notification){
        return new NotificationDTO(
                notification.getId(),
                notification.getLocalDateTime(),
                notification.isRead(),
                NewsDTO.from(notification.getNews())
        );
    }
}
