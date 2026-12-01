ALTER TABLE users ADD COLUMN role VARCHAR(20) NOT NULL DEFAULT 'USER';

UPDATE users SET role = 'ADMIN' WHERE name = 'admin';

INSERT INTO users (name, password, enabled, role)
VALUES ('user', '$2a$10$mJcfMj4MMAFslbw.1LbsbeYOy7UiYJiuVNYI7Fa7zs7jQra13O5lu', TRUE, 'USER');