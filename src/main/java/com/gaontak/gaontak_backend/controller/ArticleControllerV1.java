package com.gaontak.gaontak_backend.controller;

import com.gaontak.gaontak_backend.entity.Article;
import com.gaontak.gaontak_backend.service.ArticleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gaontak/v1/articles")
public class ArticleControllerV1 {

    private final ArticleService service;

    public ArticleControllerV1(ArticleService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Article create(@RequestBody Article article) {
        return service.createArticle(article);
    }
}