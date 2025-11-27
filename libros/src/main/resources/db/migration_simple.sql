-- Script de migración SIMPLE para cambiar la columna genero a genero_id
-- ADVERTENCIA: Este script elimina todos los libros existentes
-- Usa este script solo si NO tienes datos importantes en la tabla libro

-- Eliminar la tabla libro existente
DROP TABLE IF EXISTS libro;

-- Recrear la tabla libro con la nueva estructura
CREATE TABLE libro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    genero_id INT NOT NULL,
    autor_id INT NOT NULL,
    isbn VARCHAR(50) NOT NULL,
    numero_paginas INT NOT NULL,
    fecha_publicacion DATE NOT NULL,
    FOREIGN KEY (genero_id) REFERENCES genero(id),
    FOREIGN KEY (autor_id) REFERENCES autor(id)
);

-- Verificar la estructura de la tabla
DESCRIBE libro;
