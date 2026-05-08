CREATE TABLE horses (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description TEXT,
    born_date   DATE,
    weight      DOUBLE,
    type_id     BIGINT,
    CONSTRAINT fk_horse_type FOREIGN KEY (type_id) REFERENCES types (id)
);
