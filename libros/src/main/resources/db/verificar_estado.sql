-- Script de verificación del estado de la base de datos
-- Ejecuta esto para verificar que todo está correcto

-- 1. Verificar que autor_genero NO existe
SELECT 'Verificando tablas...' AS paso;
SHOW TABLES LIKE '%genero%';

-- 2. Verificar que libro_genero existe
SELECT 'Verificando estructura de libro_genero...' AS paso;
DESCRIBE libro_genero;

-- 3. Verificar géneros disponibles
SELECT 'Géneros disponibles:' AS paso;
SELECT id, nombre_genero, descripcion FROM genero;

-- 4. Verificar libros y sus géneros
SELECT 'Libros con géneros asignados:' AS paso;
SELECT 
    l.id AS libro_id,
    l.titulo,
    GROUP_CONCAT(g.nombre_genero SEPARATOR ', ') AS generos
FROM libro l
LEFT JOIN libro_genero lg ON l.id = lg.libro_id
LEFT JOIN genero g ON lg.genero_id = g.id
GROUP BY l.id, l.titulo;
