package com.gaontak.gaontak_backend.dto;

import com.gaontak.gaontak_backend.enums.ArticleType;

import java.time.LocalDateTime;
import java.util.UUID;

public class ArticleDetail {
    private UUID id;
    private String title;
    private String slug;
    private String summary;
    private String content;
    private String coverImageUrl;
    private String videoUrl;
    private ArticleType type;
    private boolean featured;
    private LocalDateTime publishedDate;
    private String authorName;

        // constructor + getters

    public ArticleDetail(UUID id,
                         String title,
                         String slug,
                         String summary,
                         String content,
                         String coverImageUrl,
                         String videoUrl,
                         ArticleType type,
                         boolean featured,
                         LocalDateTime publishedDate,
                         String authorName) {
        this.id = id;
        this.title = title;
        this.slug = slug;
        this.content = content;
        this.summary = summary;
        this.type = type;
        this.videoUrl = videoUrl;
        this.coverImageUrl = coverImageUrl;
        this.featured = featured;
        this.publishedDate = publishedDate;
        this.authorName = authorName;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getCoverImageUrl() {
        return coverImageUrl;
    }

    public void setCoverImageUrl(String coverImageUrl) {
        this.coverImageUrl = coverImageUrl;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public ArticleType getType() {
        return type;
    }

    public void setType(ArticleType type) {
        this.type = type;
    }

    public boolean isFeatured() {
        return featured;
    }

    public void setFeatured(boolean featured) {
        this.featured = featured;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public LocalDateTime getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(LocalDateTime publishedDate) {
        this.publishedDate = publishedDate;
    }
}
