-- ============================================
-- SCRIPT COMPLETO DE MIGRACIÓN Y LIMPIEZA
-- Base de datos: biblioteca_db
-- ============================================

USE biblioteca_db;

-- ============================================
-- PASO 1: Migración N:M Libro-Género
-- ============================================

-- 1.1: Crear tabla intermedia libro_genero (si no existe)
CREATE TABLE IF NOT EXISTS libro_genero (
    libro_id INT NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (libro_id, genero_id),
    FOREIGN KEY (libro_id) REFERENCES libro(id) ON DELETE CASCADE,
    FOREIGN KEY (genero_id) REFERENCES genero(id) ON DELETE CASCADE
);

-- 1.2: Migrar datos existentes (solo si la columna genero_id existe)
-- Primero verificamos si existe la columna
SET @column_exists = (
    SELECT COUNT(*) 
    FROM INFORMATION_SCHEMA.COLUMNS 
    WHERE TABLE_SCHEMA = 'biblioteca_db' 
    AND TABLE_NAME = 'libro' 
    AND COLUMN_NAME = 'genero_id'
);

-- Si existe, migramos los datos
INSERT IGNORE INTO libro_genero (libro_id, genero_id)
SELECT id, genero_id 
FROM libro 
WHERE genero_id IS NOT NULL
AND EXISTS (
    SELECT 1 
    FROM INFORMATION_SCHEMA.COLUMNS 
    WHERE TABLE_SCHEMA = 'biblioteca_db' 
    AND TABLE_NAME = 'libro' 
    AND COLUMN_NAME = 'genero_id'
);

-- 1.3: Eliminar la clave foránea (si existe)
SET @fk_exists = (
    SELECT COUNT(*) 
    FROM INFORMATION_SCHEMA.TABLE_CONSTRAINTS 
    WHERE CONSTRAINT_SCHEMA = 'biblioteca_db' 
    AND TABLE_NAME = 'libro' 
    AND CONSTRAINT_NAME = 'fk_libro_genero'
);

SET @sql = IF(@fk_exists > 0, 
    'ALTER TABLE libro DROP FOREIGN KEY fk_libro_genero', 
    'SELECT "FK no existe" AS mensaje'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 1.4: Eliminar la columna genero_id (si existe)
SET @sql = IF(@column_exists > 0,
    'ALTER TABLE libro DROP COLUMN genero_id',
    'SELECT "Columna genero_id ya no existe" AS mensaje'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- ============================================
-- PASO 2: Limpieza de Autor-Género
-- ============================================

-- 2.1: Eliminar tabla autor_genero (si existe)
DROP TABLE IF EXISTS autor_genero;

-- ============================================
-- PASO 3: Verificación
-- ============================================

SELECT '=== VERIFICACIÓN DE TABLAS ===' AS paso;
SHOW TABLES LIKE '%genero%';

SELECT '=== ESTRUCTURA DE libro ===' AS paso;
DESCRIBE libro;

SELECT '=== ESTRUCTURA DE libro_genero ===' AS paso;
DESCRIBE libro_genero;

SELECT '=== GÉNEROS DISPONIBLES ===' AS paso;
SELECT id, nombre_genero, descripcion FROM genero;

SELECT '=== LIBROS CON GÉNEROS ===' AS paso;
SELECT 
    l.id AS libro_id,
    l.titulo,
    GROUP_CONCAT(g.nombre_genero SEPARATOR ', ') AS generos
FROM libro l
LEFT JOIN libro_genero lg ON l.id = lg.libro_id
LEFT JOIN genero g ON lg.genero_id = g.id
GROUP BY l.id, l.titulo;

SELECT '=== MIGRACIÓN COMPLETADA ===' AS resultado;
