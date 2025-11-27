-- Script simple para verificar el estado actual
USE biblioteca_db;

-- Ver todas las tablas
SHOW TABLES;

-- Ver estructura de libro
DESCRIBE libro;

-- Ver si existe libro_genero
SELECT COUNT(*) as tabla_existe FROM INFORMATION_SCHEMA.TABLES 
WHERE TABLE_SCHEMA = 'biblioteca_db' AND TABLE_NAME = 'libro_genero';
