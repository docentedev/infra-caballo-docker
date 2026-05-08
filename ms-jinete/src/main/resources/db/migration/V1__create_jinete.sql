CREATE TABLE jinetes (
    id               BIGSERIAL PRIMARY KEY,
    name             VARCHAR(100) NOT NULL,
    caballo_id       BIGINT,
    carreras_ganadas INTEGER DEFAULT 0
);
