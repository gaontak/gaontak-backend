package com.gaontak.gaontak_backend.repository;

import com.gaontak.gaontak_backend.entity.Article;
import com.gaontak.gaontak_backend.enums.ArticleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ArticleRepository extends JpaRepository<Article, UUID> {

    Optional<Article> findBySlug(String slug);

    List<Article> findTop20ByTypeOrderByPublishedDateDesc(ArticleType type);

    Page<Article> findByTypeOrderByPublishedDateDesc(ArticleType type, Pageable pageable);

    Page<Article> findByTypeAndTitleContainingIgnoreCaseOrderByPublishedDateDesc(
            ArticleType type,
            String title,
            Pageable pageable
    );
}