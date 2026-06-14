package com.gaontak.gaontak_backend.service;

import com.gaontak.gaontak_backend.dto.ArticleCard;
import com.gaontak.gaontak_backend.dto.ArticleDetail;
import com.gaontak.gaontak_backend.dto.PageResponse;
import com.gaontak.gaontak_backend.entity.Article;
import com.gaontak.gaontak_backend.entity.User;
import com.gaontak.gaontak_backend.enums.ArticleType;
import com.gaontak.gaontak_backend.exception.ResourceNotFoundException;
import com.gaontak.gaontak_backend.repository.ArticleRepository;
import com.gaontak.gaontak_backend.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

@Service
public class ArticleService {

    private final ArticleRepository repository;
    private final UserRepository userRepository;

    public ArticleService(ArticleRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public Article createArticle(Article article, Authentication authentication) {

        String email = authentication.getName();

        User user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        article.setAuthorId(user.getId());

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

    public List<ArticleCard> getFeedArticles(ArticleType type) {

        return repository.findTop20ByTypeOrderByPublishedDateDesc(type)
                .stream()
                .map(this::mapToCard)
                .toList();
    }


    public ArticleDetail getArticleBySlug(String slug) {
        Article article = repository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found: " + slug));
        return new ArticleDetail(
                article.getId(),
                article.getTitle(),
                article.getSlug(),
                article.getSummary(),
                article.getContent(),
                article.getCoverImageUrl(),
                article.getVideoUrl(),
                article.getType(),
                article.isFeatured(),
                article.getPublishedDate(),
                article.getAuthor() != null
                        ? article.getAuthor().getName()
                        : null
        );
    }

    public PageResponse<ArticleCard> getNewsArchive(ArticleType type, Pageable pageable) {

        Page<Article> pageResult =
                    repository.findByTypeOrderByPublishedDateDesc(type, pageable);

        List<ArticleCard> content = pageResult.getContent()
                .stream()
                .map(this::mapToCard)
                .toList();

        return new PageResponse<>(
                content,
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements(),
                pageResult.getTotalPages(),
                pageResult.isLast()
        );
    }

    public PageResponse<ArticleCard> searchByTitle(ArticleType type, String query, Pageable pageable) {

        Page<Article> pageResult =
                repository.findByTypeAndTitleContainingIgnoreCaseOrderByPublishedDateDesc(
                        type,
                        query,
                        pageable
                );

        List<ArticleCard> content = pageResult.getContent()
                .stream()
                .map(this::mapToCard)
                .toList();

        return new PageResponse<>(
                content,
                pageResult.getNumber(),
                pageResult.getSize(),
                pageResult.getTotalElements(),
                pageResult.getTotalPages(),
                pageResult.isLast()
        );
    }

    private ArticleCard mapToCard(Article article) {
        return new ArticleCard(
                article.getId(),
                article.getTitle(),
                article.getSlug(),
                article.getSummary(),
                article.getCoverImageUrl(),
                article.getType(), // since it's enum now
                article.isFeatured(),
                article.getPublishedDate(),
                article.getAuthor() != null
                        ? article.getAuthor().getName()
                        : null
        );
    }

}