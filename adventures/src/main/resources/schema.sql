DROP TABLE IF EXISTS adventure_reviews;
DROP TABLE IF EXISTS gear_requirements;
DROP TABLE IF EXISTS time_slots;
DROP TABLE IF EXISTS adventures;
DROP TABLE IF EXISTS adventure_categories;

CREATE TABLE adventure_categories (
                                      id          BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      name        VARCHAR(100) NOT NULL,
                                      description TEXT
);

CREATE TABLE adventures (
                            id               BIGINT AUTO_INCREMENT PRIMARY KEY,
                            category_id      BIGINT,
                            title            VARCHAR(200) NOT NULL,
                            description      TEXT,
                            difficulty_level VARCHAR(50),
                            base_price       DOUBLE,
                            CONSTRAINT fk_adventure_category
                                FOREIGN KEY (category_id) REFERENCES adventure_categories(id)
);

CREATE TABLE time_slots (
                            id                BIGINT AUTO_INCREMENT PRIMARY KEY,
                            adventure_id      BIGINT NOT NULL,
                            start_time        TIMESTAMP NOT NULL,
                            end_time          TIMESTAMP NOT NULL,
                            max_participants  INT NOT NULL,
                            current_occupancy INT NOT NULL DEFAULT 0,
                            CONSTRAINT chk_occupancy
                                CHECK (current_occupancy <= max_participants),
                            CONSTRAINT fk_slot_adventure
                                FOREIGN KEY (adventure_id) REFERENCES adventures(id)
);

CREATE TABLE gear_requirements (
                                   id           BIGINT AUTO_INCREMENT PRIMARY KEY,
                                   adventure_id BIGINT NOT NULL,
                                   item_name    VARCHAR(150) NOT NULL,
                                   is_mandatory BOOLEAN NOT NULL DEFAULT FALSE,
                                   CONSTRAINT fk_gear_adventure
                                       FOREIGN KEY (adventure_id) REFERENCES adventures(id)
);

CREATE TABLE adventure_reviews (
                                   id           BIGINT AUTO_INCREMENT PRIMARY KEY,
                                   adventure_id BIGINT NOT NULL,
                                   rating       INT NOT NULL,
                                   comment      TEXT,
                                   created_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                   CONSTRAINT chk_rating CHECK (rating BETWEEN 1 AND 5),
                                   CONSTRAINT fk_review_adventure
                                       FOREIGN KEY (adventure_id) REFERENCES adventures(id)
);