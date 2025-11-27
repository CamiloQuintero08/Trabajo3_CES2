-- ============================================
-- COPIA Y PEGA TODO ESTE ARCHIVO EN MYSQL
-- ============================================

USE biblioteca_db;

-- 1. Crear tabla libro_genero
CREATE TABLE IF NOT EXISTS libro_genero (
    libro_id INT NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (libro_id, genero_id),
    FOREIGN KEY (libro_id) REFERENCES libro(id) ON DELETE CASCADE,
    FOREIGN KEY (genero_id) REFERENCES genero(id) ON DELETE CASCADE
);

-- 2. Eliminar tabla autor_genero
DROP TABLE IF EXISTS autor_genero;

-- 3. Verificar que todo está bien
SELECT '✅ MIGRACIÓN COMPLETADA' AS resultado;
SELECT 'Tablas con genero:' AS info;
SHOW TABLES LIKE '%genero%';
