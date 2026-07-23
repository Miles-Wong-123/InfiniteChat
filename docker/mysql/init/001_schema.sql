CREATE DATABASE IF NOT EXISTS `infiniteChat`
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE `infiniteChat`;

CREATE TABLE IF NOT EXISTS `user` (
    `user_id` BIGINT NOT NULL,
    `user_name` VARCHAR(64) NOT NULL,
    `password` VARCHAR(255) NOT NULL,
    `email` VARCHAR(255) DEFAULT NULL,
    `phone` VARCHAR(32) NOT NULL,
    `avatar` VARCHAR(1024) DEFAULT NULL,
    `signature` VARCHAR(255) DEFAULT NULL,
    `gender` TINYINT NOT NULL DEFAULT 2,
    `status` TINYINT NOT NULL DEFAULT 1,
    `created_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `updated_at` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`user_id`),
    UNIQUE KEY `uk_user_phone` (`phone`),
    UNIQUE KEY `uk_user_email` (`email`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
