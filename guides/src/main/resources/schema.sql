DROP TABLE IF EXISTS certifications;
DROP TABLE IF EXISTS guide_languages;
DROP TABLE IF EXISTS guides;
DROP TABLE IF EXISTS languages;

CREATE TABLE languages (
                           id            BIGINT AUTO_INCREMENT PRIMARY KEY,
                           language_name VARCHAR(100) NOT NULL,
                           language_code VARCHAR(10)  NOT NULL UNIQUE
);

CREATE TABLE guides (
                        id         BIGINT AUTO_INCREMENT PRIMARY KEY,
                        first_name VARCHAR(100) NOT NULL,
                        last_name  VARCHAR(100) NOT NULL,
                        bio        TEXT,
                        rating     DOUBLE DEFAULT 0.0,
                        email VARCHAR(200),
                        phone VARCHAR(50)
);

CREATE TABLE guide_languages (
                                 guide_id    BIGINT NOT NULL,
                                 language_id BIGINT NOT NULL,
                                 PRIMARY KEY (guide_id, language_id),
                                 CONSTRAINT fk_gl_guide
                                     FOREIGN KEY (guide_id)    REFERENCES guides(id),
                                 CONSTRAINT fk_gl_language
                                     FOREIGN KEY (language_id) REFERENCES languages(id)
);

CREATE TABLE certifications (
                                id          BIGINT AUTO_INCREMENT PRIMARY KEY,
                                guide_id    BIGINT NOT NULL,
                                name        VARCHAR(200) NOT NULL,
                                issuing_body VARCHAR(200),
                                expiry_date DATE NOT NULL,
                                CONSTRAINT fk_cert_guide
                                    FOREIGN KEY (guide_id) REFERENCES guides(id)
);