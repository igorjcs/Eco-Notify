package com.econotify.eco.controller;

import com.econotify.eco.config.SecurityConfig;
import com.econotify.eco.model.News;
import com.econotify.eco.service.NewsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name= "News", description = "Controller de Notícias")
@SecurityRequirement(name = SecurityConfig.SECURITY)
@RequestMapping("/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @PostMapping
    @Operation(summary = "Publicar uma notícia")
    public ResponseEntity<News> createNews(@RequestBody News news){
        News savedNews = newsService.createNews(news).getBody();
        return ResponseEntity.ok(savedNews);
    }

    @GetMapping
    @Operation(summary = "Listar todas as notícias")
    public ResponseEntity<?> getAllNews(){
        return ResponseEntity.ok(newsService.findAll());
    }

}
