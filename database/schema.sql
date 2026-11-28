CREATE DATABASE IF NOT EXISTS sandbox_institute
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE sandbox_institute;

CREATE TABLE IF NOT EXISTS enquiries (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(120) NOT NULL,
    phone VARCHAR(25) NOT NULL,
    email VARCHAR(190) NOT NULL,
    course VARCHAR(180) NOT NULL,
    campus VARCHAR(180) NOT NULL,
    message TEXT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_enquiries_created_at (created_at),
    INDEX idx_enquiries_email (email),
    INDEX idx_enquiries_course (course)
) ENGINE=InnoDB;
