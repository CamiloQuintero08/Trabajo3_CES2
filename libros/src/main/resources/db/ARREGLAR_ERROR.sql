-- ============================================
-- SCRIPT PARA ARREGLAR EL ERROR
-- COPIA Y PEGA ESTO EN MYSQL
-- ============================================

USE biblioteca_db;

-- 1. Ver la estructura actual de libro
SELECT 'Estructura ANTES:' AS paso;
DESCRIBE libro;

-- 2. Eliminar la clave foránea si existe
SET @fk_name = (
    SELECT CONSTRAINT_NAME 
    FROM INFORMATION_SCHEMA.KEY_COLUMN_USAGE 
    WHERE TABLE_SCHEMA = 'biblioteca_db' 
    AND TABLE_NAME = 'libro' 
    AND COLUMN_NAME = 'genero_id'
    LIMIT 1
);

SET @sql = IF(@fk_name IS NOT NULL, 
    CONCAT('ALTER TABLE libro DROP FOREIGN KEY ', @fk_name), 
    'SELECT "No hay FK para eliminar" AS mensaje'
);
PREPARE stmt FROM @sql;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 3. Eliminar la columna genero_id
ALTER TABLE libro DROP COLUMN IF EXISTS genero_id;

-- 4. Ver la estructura DESPUÉS
SELECT 'Estructura DESPUÉS:' AS paso;
DESCRIBE libro;

SELECT '✅ COLUMNA ELIMINADA - REINICIA LA APLICACIÓN' AS resultado;
