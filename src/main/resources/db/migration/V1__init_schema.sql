CREATE TABLE users
(
    id       BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role     VARCHAR(50)  NOT NULL
);

CREATE TABLE chat_sessions
(
    id         BIGSERIAL PRIMARY KEY,
    title      VARCHAR(255) NOT NULL,
    user_id    BIGINT       NOT NULL REFERENCES users (id),
    created_at TIMESTAMP    NOT NULL,
    updated_at TIMESTAMP    NOT NULL
);

CREATE TABLE chat_messages
(
    id         BIGSERIAL PRIMARY KEY,
    session_id BIGINT      NOT NULL REFERENCES chat_sessions (id) ON DELETE CASCADE,
    role       VARCHAR(50) NOT NULL,
    content    TEXT        NOT NULL,
    created_at TIMESTAMP   NOT NULL
);

CREATE TABLE ai_models
(
    id               BIGSERIAL PRIMARY KEY,
    name             VARCHAR(255) NOT NULL UNIQUE,
    required_ram_mb  INTEGER,
    required_vram_mb INTEGER,
    is_available     BOOLEAN
);

CREATE INDEX idx_session_user ON chat_sessions (user_id);
CREATE INDEX idx_session_user_updated ON chat_sessions (user_id, updated_at);
CREATE INDEX idx_message_session ON chat_messages (session_id);
CREATE INDEX idx_message_session_created ON chat_messages (session_id, created_at);