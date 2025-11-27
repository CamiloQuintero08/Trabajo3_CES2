-- Script de limpieza: Eliminar relación Autor-Género
-- Base de datos: biblioteca_db

-- Eliminar tabla autor_genero
DROP TABLE IF EXISTS autor_genero;

-- Verificar que libro_genero existe y está correcta
DESCRIBE libro_genero;

-- Verificar que la tabla genero no tiene referencias a autor_genero
SHOW CREATE TABLE genero;

-- Listar todas las tablas para confirmar
SHOW TABLES;
