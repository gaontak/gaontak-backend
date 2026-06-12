package com.gaontak.gaontak_backend.service;

import com.gaontak.gaontak_backend.entity.Article;
import com.gaontak.gaontak_backend.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.Locale;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    public Article createArticle(Article article) {
        article.setSlug(generateSlug(article.getTitle()));
        return repository.save(article);
    }

    private String generateSlug(String title) {
        String base = Normalizer.normalize(title, Normalizer.Form.NFD)
                .replaceAll("[^\\w\\s-]", "")
                .trim()
                .toLowerCase(Locale.ENGLISH)
                .replaceAll("\\s+", "-");

        String timestamp = String.valueOf(System.currentTimeMillis());

        return base + "-" + timestamp;
    }
}