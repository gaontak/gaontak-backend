package com.gaontak.gaontak_backend.controller;

import com.gaontak.gaontak_backend.dto.ArticleCard;
import com.gaontak.gaontak_backend.dto.ArticleDetail;
import com.gaontak.gaontak_backend.dto.PageResponse;
import com.gaontak.gaontak_backend.entity.Article;
import com.gaontak.gaontak_backend.enums.ArticleType;
import com.gaontak.gaontak_backend.service.ArticleService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gaontak/v1/articles")
public class ArticleControllerV1 {

    private final ArticleService service;

    public ArticleControllerV1(ArticleService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public Article create(@RequestBody @Valid Article article,
                          Authentication authentication) {
        return service.createArticle(article, authentication);
    }

    @GetMapping("/feed/{type}")
    public List<ArticleCard> getFeed(@PathVariable ArticleType type) {
        return service.getFeedArticles(type);
    }

    @GetMapping("/{slug}")
    public ArticleDetail getBySlug(@PathVariable String slug) {
        return service.getArticleBySlug(slug);
    }

    @GetMapping("/archive/{type}")
    public PageResponse<ArticleCard> getArchive(
            @PathVariable ArticleType type,
            Pageable pageable
    ) {
        return service.getNewsArchive(type, pageable);
    }

    @GetMapping("/search/{type}")
    public PageResponse<ArticleCard> searchByTitle(
            @PathVariable ArticleType type,
            @RequestParam String q,
            Pageable pageable
    ) {
        return service.searchByTitle(type, q, pageable);
    }

}