CREATE DATABASE IF NOT EXISTS plataforma_musica
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE plataforma_musica;

-- Tabla de Artistas
CREATE TABLE artistas (
                          id_artista INT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          pais VARCHAR(50),
                          fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de Canciones
CREATE TABLE canciones (
                           id_cancion INT AUTO_INCREMENT PRIMARY KEY,
                           titulo VARCHAR(150) NOT NULL,
                           duracion_segundos INT NOT NULL,
                           genero VARCHAR(50),
                           fecha_lanzamiento DATE,
                           id_artista INT NOT NULL,
                           FOREIGN KEY (id_artista) REFERENCES artistas(id_artista) ON DELETE CASCADE
);

-- Tabla de Oyentes (Usuarios)
CREATE TABLE oyentes (
                         id_oyente INT AUTO_INCREMENT PRIMARY KEY,
                         nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
                         email VARCHAR(100) NOT NULL UNIQUE,
                         pais VARCHAR(50),
                         fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de Reproducciones (Relación Muchos a Muchos)
CREATE TABLE reproducciones (
                                id_reproduccion BIGINT AUTO_INCREMENT PRIMARY KEY,
                                id_oyente INT NOT NULL,
                                id_cancion INT NOT NULL,
                                fecha_reproduccion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                FOREIGN KEY (id_oyente) REFERENCES oyentes(id_oyente) ON DELETE CASCADE,
                                FOREIGN KEY (id_cancion) REFERENCES canciones(id_cancion) ON DELETE CASCADE,
                                INDEX idx_cancion (id_cancion),
                                INDEX idx_oyente (id_oyente)
);
USE plataforma_musica;

-- 1. Insertar Artistas
INSERT INTO artistas (nombre, pais) VALUES
                                        ('Rosalía', 'España'),
                                        ('Bad Bunny', 'Puerto Rico'),
                                        ('Daft Punk', 'Francia'),
                                        ('Soda Stereo', 'Argentina'),
                                        ('The Weeknd', 'Canadá'),
                                        ('Aitana', 'España');

-- 2. Insertar Canciones (asociadas a los id_artista del 1 al 6)
INSERT INTO canciones (titulo, duracion_segundos, genero, fecha_lanzamiento, id_artista) VALUES
                                                                                             ('Malamente', 150, 'Pop Flamenco', '2018-05-30', 1),
                                                                                             ('SAOKO', 137, 'Urbano', '2022-02-04', 1),
                                                                                             ('Tití Me Preguntó', 243, 'Reggaetón', '2022-05-06', 2),
                                                                                             ('Ojitos Lindos', 258, 'Indie Pop', '2022-05-06', 2),
                                                                                             ('Get Lucky', 369, 'Electrónica', '2013-04-19', 3),
                                                                                             ('One More Time', 320, 'Electrónica', '2000-11-30', 3),
                                                                                             ('De Música Ligera', 212, 'Rock en Español', '1990-08-07', 4),
                                                                                             ('Persiana Americana', 292, 'Rock en Español', '1986-11-21', 4),
                                                                                             ('Blinding Lights', 200, 'Synthwave', '2019-11-29', 5),
                                                                                             ('Starboy', 230, 'R&B', '2016-09-21', 5),
                                                                                             ('Las Babys', 153, 'Pop Dance', '2023-06-07', 6),
                                                                                             ('Vas a Quedarte', 226, 'Pop', '2018-11-30', 6);

-- 3. Insertar Oyentes (Usuarios)
INSERT INTO oyentes (nombre_usuario, email, pais) VALUES
                                                      ('carlos_madrid', 'carlos.m@email.com', 'España'),
                                                      ('laura_bcn', 'laura.gomez@email.com', 'España'),
                                                      ('mateo_ba', 'mateo.fernandez@email.com', 'Argentina'),
                                                      ('sofia_mx', 'sofia.lopez@email.com', 'México'),
                                                      ('lucas_cl', 'lucas.silva@email.com', 'Chile'),
                                                      ('elena_co', 'elena.torres@email.com', 'Colombia');

-- 4. Insertar Reproducciones (id_oyente del 1 al 6, id_cancion del 1 al 12)
INSERT INTO reproducciones (id_oyente, id_cancion, fecha_reproduccion) VALUES
                                                                           (1, 1, '2026-12-10 09:15:00'),
                                                                           (1, 5, '2026-12-10 09:18:00'),
                                                                           (1, 9, '2026-12-10 14:30:00'),
                                                                           (1, 1, '2026-12-11 08:45:00'),
                                                                           (2, 2, '2026-12-11 11:20:00'),
                                                                           (2, 11, '2026-12-11 11:25:00'),
                                                                           (2, 12, '2026-12-12 19:00:00'),
                                                                           (2, 9, '2026-12-12 19:05:00'),
                                                                           (3, 7, '2026-12-12 21:10:00'),
                                                                           (3, 8, '2026-12-12 21:15:00'),
                                                                           (3, 7, '2026-12-13 10:00:00'),
                                                                           (3, 5, '2026-12-13 16:40:00'),
                                                                           (4, 3, '2026-12-14 13:05:00'),
                                                                           (4, 4, '2026-12-14 13:10:00'),
                                                                           (4, 9, '2026-12-14 18:22:00'),
                                                                           (4, 1, '2026-12-15 09:30:00'),
                                                                           (5, 6, '2026-12-15 20:15:00'),
                                                                           (5, 10, '2026-12-15 20:22:00'),
                                                                           (5, 7, '2026-12-16 12:00:00'),
                                                                           (6, 3, '2026-12-16 15:45:00'),
                                                                           (6, 4, '2026-12-16 15:50:00'),
                                                                           (6, 9, '2026-12-17 08:10:00'),
                                                                           (6, 11, '2026-12-17 17:30:00'),
                                                                           (1, 7, '2026-12-17 20:00:00'),
                                                                           (2, 3, '2026-12-17 21:15:00');