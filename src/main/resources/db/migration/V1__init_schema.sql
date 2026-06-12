CREATE TABLE users (
    id UUID PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(200) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE articles (
    id UUID PRIMARY KEY,
    title VARCHAR(300) NOT NULL,
    slug VARCHAR(400) UNIQUE NOT NULL,
    summary TEXT,
    content TEXT NOT NULL,
    cover_image_url TEXT,
    video_url TEXT,
    tags TEXT,
    type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    featured BOOLEAN DEFAULT FALSE,
    published_date TIMESTAMP,
    author_id UUID,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT fk_author
        FOREIGN KEY (author_id) REFERENCES users(id)
);

CREATE INDEX idx_articles_type ON articles(type);
CREATE INDEX idx_articles_featured ON articles(featured);
CREATE INDEX idx_articles_published_date ON articles(published_date DESC);