package com.gaontak.gaontak_backend.dto;

import com.gaontak.gaontak_backend.enums.ArticleType;

import java.time.LocalDateTime;
import java.util.UUID;

public class ArticleCard {
    private UUID id;
    private String title;
    private String slug;
    private String summary;
    private String coverImageUrl;
    private ArticleType type;
    private boolean featured;
    private LocalDateTime publishedDate;
    private String authorName;

    public ArticleCard(UUID id, String title, String slug,
                       String summary, String coverImageUrl,
                       ArticleType type, boolean featured,
                       LocalDateTime publishedDate, String authorName) {
        this.id = id;
        this.title = title;
        this.slug = slug;
        this.summary = summary;
        this.coverImageUrl = coverImageUrl;
        this.type = type;
        this.featured = featured;
        this.publishedDate = publishedDate;
        this.authorName = authorName;

    }

    // getters only (important)

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSlug() {
        return slug;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isFeatured() {
        return featured;
    }

    public ArticleType getType() {
        return type;
    }

    public LocalDateTime getPublishedDate() {
        return publishedDate;
    }

    public String getAuthorName() {
        return authorName;
    }
}