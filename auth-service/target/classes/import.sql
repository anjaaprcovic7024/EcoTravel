-- Roles
INSERT INTO roles (name) VALUES ('ADMIN');
INSERT INTO roles (name) VALUES ('GUEST');
INSERT INTO roles (name) VALUES ('GUIDE');

-- Users (API keys)
INSERT INTO users (username, api_key, role_id) VALUES ('admin', 'admin-api-key-2025', 1);
INSERT INTO users (username, api_key, role_id) VALUES ('guest1', 'guest-api-key-2025', 2);
INSERT INTO users (username, api_key, role_id) VALUES ('guide1', 'guide-api-key-2025', 3);
