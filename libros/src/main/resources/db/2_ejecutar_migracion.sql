-- ============================================
-- PASO 2: EJECUTAR ESTE SCRIPT
-- ============================================
USE biblioteca_db;

-- 1. Crear tabla libro_genero si no existe
CREATE TABLE IF NOT EXISTS libro_genero (
    libro_id INT NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (libro_id, genero_id),
    FOREIGN KEY (libro_id) REFERENCES libro(id) ON DELETE CASCADE,
    FOREIGN KEY (genero_id) REFERENCES genero(id) ON DELETE CASCADE
);

SELECT 'Tabla libro_genero creada o ya existe' AS resultado;

-- 2. Verificar si existe la columna genero_id en libro
SELECT COLUMN_NAME 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = 'biblioteca_db' 
AND TABLE_NAME = 'libro' 
AND COLUMN_NAME = 'genero_id';

-- 3. Si existe genero_id, migrar datos
-- (Ejecuta esto solo si el SELECT anterior devolvió resultados)
-- INSERT IGNORE INTO libro_genero (libro_id, genero_id)
-- SELECT id, genero_id FROM libro WHERE genero_id IS NOT NULL;

-- 4. Eliminar tabla autor_genero si existe
DROP TABLE IF EXISTS autor_genero;

SELECT 'Tabla autor_genero eliminada' AS resultado;

-- 5. Mostrar estado final
SELECT 'VERIFICACIÓN FINAL:' AS paso;
SHOW TABLES LIKE '%genero%';

DESCRIBE libro_genero;
