package com.econotify.eco.service;

import com.econotify.eco.model.News;
import com.econotify.eco.repository.NewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class NewsService {

    @Autowired
    private NewsRepository newsRepository;

    @Autowired
    private NotificationService notificationService;

    public NewsService(NewsRepository newsRepository, NotificationService notificationService) {
        this.newsRepository = newsRepository;
        this.notificationService = notificationService;
    }

    public ResponseEntity<News> createNews(News news){
        try {
            News savedNews = newsRepository.save(news);
            notificationService.notifyUsersByInterests(savedNews);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedNews);
        } catch (Exception e) {
            e.printStackTrace(); // para ver a causa real no log
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Não foi possível criar News.");
        }
    }

    public List<News> findAll(){
        try {
            return newsRepository.findAll();
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro ao buscar no servidor");
        }
    }


}
