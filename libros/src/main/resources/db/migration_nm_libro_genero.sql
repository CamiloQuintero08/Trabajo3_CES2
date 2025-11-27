-- Script de migración para convertir Libro-Género de N:1 a N:M
-- Base de datos: biblioteca_db

-- Paso 1: Crear tabla intermedia libro_genero
CREATE TABLE IF NOT EXISTS libro_genero (
    libro_id INT NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (libro_id, genero_id),
    FOREIGN KEY (libro_id) REFERENCES libro(id) ON DELETE CASCADE,
    FOREIGN KEY (genero_id) REFERENCES genero(id) ON DELETE CASCADE
);

-- Paso 2: Migrar datos existentes de libro.genero_id a libro_genero
-- Solo si hay libros con géneros asignados
INSERT INTO libro_genero (libro_id, genero_id)
SELECT id, genero_id 
FROM libro 
WHERE genero_id IS NOT NULL;

-- Paso 3: Eliminar la clave foránea de libro.genero_id
ALTER TABLE libro DROP FOREIGN KEY IF EXISTS fk_libro_genero;

-- Paso 4: Eliminar la columna genero_id de la tabla libro
ALTER TABLE libro DROP COLUMN genero_id;

-- Verificar las estructuras
DESCRIBE libro;
DESCRIBE libro_genero;

-- Verificar que los datos se migraron correctamente
SELECT l.id, l.titulo, GROUP_CONCAT(g.nombre_genero SEPARATOR ', ') AS generos
FROM libro l
LEFT JOIN libro_genero lg ON l.id = lg.libro_id
LEFT JOIN genero g ON lg.genero_id = g.id
GROUP BY l.id, l.titulo;
