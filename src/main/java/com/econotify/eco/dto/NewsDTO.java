package com.econotify.eco.dto;

import com.econotify.eco.model.News;

import java.util.List;
import java.util.UUID;

public record NewsDTO(UUID id, String name, String description, String font, List<String> tags) {
    public static NewsDTO from(News news) {
        return new NewsDTO(
                news.getId(),
                news.getName(),
                news.getDescription(),
                news.getFont(),
                news.getTags()
        );
    }
}
