select *
from users;

CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    role VARCHAR(50) NOT NULL -- Aquí se guardará 'ADMIN' o 'USER'
);


INSERT INTO users (username, password, first_name, last_name, role)
VALUES (
    'admin@admin.com',
    '$2a$10$REEMPLAZA_ESTO_POR_EL_HASH_REAL',
    'Admin',
    'Principal',
    'ADMIN'
);

INSERT INTO users (username, password, first_name, last_name, role)
VALUES (
    'user@user.com',
    '$2a$10$REEMPLAZA_ESTO_POR_EL_HASH_REAL',
    'Usuario',
    'Normal',
    'USER'
);

