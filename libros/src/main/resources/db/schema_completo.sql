-- ============================================
-- SCRIPT COMPLETO DE BASE DE DATOS
-- Sistema de Gestión de Libros y Autores
-- Base de datos: biblioteca_db
-- ============================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS biblioteca_db;
USE biblioteca_db;

-- ============================================
-- TABLA: autor
-- ============================================
CREATE TABLE IF NOT EXISTS autor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_completo VARCHAR(255) NOT NULL,
    email_contacto VARCHAR(255) NOT NULL UNIQUE,
    categoria ENUM('NOVATO', 'EXPERIMENTADO', 'BESTSELLER') NOT NULL,
    fecha_nacimiento DATE NOT NULL
);

-- ============================================
-- TABLA: ficha_autor
-- ============================================
CREATE TABLE IF NOT EXISTS ficha_autor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    autor_id INT NOT NULL UNIQUE,
    sitio_web VARCHAR(255),
    biografia_breve TEXT,
    agencia_literaria VARCHAR(255),
    FOREIGN KEY (autor_id) REFERENCES autor(id) ON DELETE CASCADE
);

-- ============================================
-- TABLA: genero
-- ============================================
CREATE TABLE IF NOT EXISTS genero (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_genero VARCHAR(100) NOT NULL UNIQUE,
    descripcion TEXT,
    publico_objetivo VARCHAR(100),
    popularidad_nivel INT CHECK (popularidad_nivel BETWEEN 1 AND 10)
);

-- ============================================
-- TABLA: libro
-- ============================================
CREATE TABLE IF NOT EXISTS libro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor_id INT NOT NULL,
    isbn VARCHAR(20) NOT NULL UNIQUE,
    numero_paginas INT NOT NULL,
    fecha_publicacion DATE NOT NULL,
    FOREIGN KEY (autor_id) REFERENCES autor(id) ON DELETE CASCADE
);

-- ============================================
-- TABLA: libro_genero (Relación N:M)
-- ============================================
CREATE TABLE IF NOT EXISTS libro_genero (
    libro_id INT NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (libro_id, genero_id),
    FOREIGN KEY (libro_id) REFERENCES libro(id) ON DELETE CASCADE,
    FOREIGN KEY (genero_id) REFERENCES genero(id) ON DELETE CASCADE
);

-- ============================================
-- ÍNDICES ADICIONALES (Opcional para performance)
-- ============================================
CREATE INDEX idx_libro_autor ON libro(autor_id);
CREATE INDEX idx_ficha_autor ON ficha_autor(autor_id);
CREATE INDEX idx_libro_genero_libro ON libro_genero(libro_id);
CREATE INDEX idx_libro_genero_genero ON libro_genero(genero_id);

-- ============================================
-- DATOS DE EJEMPLO (Opcional)
-- ============================================

-- Insertar géneros de ejemplo
INSERT INTO genero (nombre_genero, descripcion, publico_objetivo, popularidad_nivel) VALUES
('Ficción', 'Narrativa imaginativa', 'Adultos', 9),
('No Ficción', 'Basado en hechos reales', 'Todos', 8),
('Ciencia Ficción', 'Historias futuristas y tecnológicas', 'Jóvenes y Adultos', 8),
('Fantasía', 'Mundos mágicos e imaginarios', 'Todos', 9),
('Misterio', 'Historias de suspenso y crimen', 'Adultos', 7),
('Romance', 'Historias de amor', 'Adultos', 8),
('Terror', 'Historias de miedo', 'Adultos', 6),
('Biografía', 'Vida de personas reales', 'Adultos', 7),
('Historia', 'Eventos históricos', 'Adultos', 6),
('Aventura', 'Historias de acción y exploración', 'Todos', 8)
ON DUPLICATE KEY UPDATE nombre_genero = nombre_genero;

-- Insertar autores de ejemplo
INSERT INTO autor (nombre_completo, email_contacto, categoria, fecha_nacimiento) VALUES
('Gabriel García Márquez', 'gabo@example.com', 'BESTSELLER', '1927-03-06'),
('Isabel Allende', 'isabel@example.com', 'BESTSELLER', '1942-08-02'),
('Jorge Luis Borges', 'borges@example.com', 'EXPERIMENTADO', '1899-08-24'),
('Julio Cortázar', 'cortazar@example.com', 'EXPERIMENTADO', '1914-08-26'),
('Mario Vargas Llosa', 'vargas@example.com', 'BESTSELLER', '1936-03-28')
ON DUPLICATE KEY UPDATE nombre_completo = nombre_completo;

-- Insertar fichas de autor de ejemplo
INSERT INTO ficha_autor (autor_id, sitio_web, biografia_breve, agencia_literaria) VALUES
(1, 'https://www.gabrielgarciamarquez.com', 'Premio Nobel de Literatura 1982', 'Carmen Balcells'),
(2, 'https://www.isabelallende.com', 'Autora chilena de renombre internacional', 'Carmen Balcells'),
(3, 'https://www.borges.org', 'Maestro del cuento corto y la poesía', 'Emecé Editores'),
(4, 'https://www.cortazar.com', 'Escritor argentino innovador', 'Sudamericana'),
(5, 'https://www.mvargasllosa.com', 'Premio Nobel de Literatura 2010', 'Carmen Balcells')
ON DUPLICATE KEY UPDATE sitio_web = sitio_web;

-- Insertar libros de ejemplo
INSERT INTO libro (titulo, autor_id, isbn, numero_paginas, fecha_publicacion) VALUES
('Cien años de soledad', 1, '978-0307474728', 417, '1967-05-30'),
('El amor en los tiempos del cólera', 1, '978-0307389732', 368, '1985-09-05'),
('La casa de los espíritus', 2, '978-1501117015', 448, '1982-01-01'),
('Paula', 2, '978-0060927219', 330, '1994-01-01'),
('Ficciones', 3, '978-0802130303', 174, '1944-01-01'),
('El Aleph', 3, '978-8420633114', 200, '1949-01-01'),
('Rayuela', 4, '978-8420471891', 600, '1963-06-28'),
('Bestiario', 4, '978-8420471907', 160, '1951-01-01'),
('La ciudad y los perros', 5, '978-8420471914', 404, '1963-01-01'),
('Conversación en La Catedral', 5, '978-8420471921', 736, '1969-01-01')
ON DUPLICATE KEY UPDATE titulo = titulo;

-- Asignar géneros a libros (Relación N:M)
INSERT INTO libro_genero (libro_id, genero_id) VALUES
-- Cien años de soledad: Ficción, Fantasía
(1, 1), (1, 4),
-- El amor en los tiempos del cólera: Ficción, Romance
(2, 1), (2, 6),
-- La casa de los espíritus: Ficción, Fantasía
(3, 1), (3, 4),
-- Paula: Biografía, No Ficción
(4, 8), (4, 2),
-- Ficciones: Ficción, Fantasía
(5, 1), (5, 4),
-- El Aleph: Ficción, Fantasía
(6, 1), (6, 4),
-- Rayuela: Ficción, Aventura
(7, 1), (7, 10),
-- Bestiario: Ficción, Misterio
(8, 1), (8, 5),
-- La ciudad y los perros: Ficción, Historia
(9, 1), (9, 9),
-- Conversación en La Catedral: Ficción, Historia
(10, 1), (10, 9)
ON DUPLICATE KEY UPDATE libro_id = libro_id;

-- ============================================
-- VERIFICACIÓN
-- ============================================
SELECT 'Base de datos creada exitosamente' AS resultado;
SELECT 'Tablas creadas:' AS info;
SHOW TABLES;

SELECT 'Total de géneros:' AS info, COUNT(*) AS total FROM genero;
SELECT 'Total de autores:' AS info, COUNT(*) AS total FROM autor;
SELECT 'Total de libros:' AS info, COUNT(*) AS total FROM libro;
SELECT 'Total de asignaciones libro-género:' AS info, COUNT(*) AS total FROM libro_genero;
