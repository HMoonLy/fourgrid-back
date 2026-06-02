-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    openid VARCHAR(64) NOT NULL UNIQUE,
    nickname VARCHAR(64),
    avatar_url VARCHAR(255),
    created_at DATETIME NOT NULL,
    INDEX idx_openid (openid)
);

-- 作品表
CREATE TABLE IF NOT EXISTS artwork (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    combined_url VARCHAR(255) NOT NULL,
    layout_type VARCHAR(32) NOT NULL,
    filter_id BIGINT,
    view_count INT DEFAULT 0,
    share_count INT DEFAULT 0,
    created_at DATETIME NOT NULL,
    FOREIGN KEY (user_id) REFERENCES user(id),
    INDEX idx_user_id (user_id)
);

-- 滤镜表
CREATE TABLE IF NOT EXISTS filter (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(64) NOT NULL,
    preview_url VARCHAR(255),
    is_free BOOLEAN DEFAULT false,
    created_at DATETIME NOT NULL
);

-- 贴纸表
CREATE TABLE IF NOT EXISTS sticker (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(64) NOT NULL,
    url VARCHAR(255) NOT NULL,
    category VARCHAR(32),
    is_free BOOLEAN DEFAULT false,
    created_at DATETIME NOT NULL,
    INDEX idx_category (category)
); 