CREATE  DATABASE IF NOT EXISTS organizador_estudios
CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE organizador_estudios;

CREATE TABLE IF NOT EXISTS asignatura (
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL UNIQUE,
profesor VARCHAR (100),
curso VARCHAR(20),
color VARCHAR(7)
);