-- Script de migración para cambiar la columna genero a genero_id
-- Base de datos: biblioteca_db
-- Tabla: libro

-- Paso 1: Agregar la nueva columna genero_id
ALTER TABLE libro 
ADD COLUMN genero_id INT NULL AFTER titulo;

-- Paso 2: Migrar datos existentes (si los hay)
-- Este paso intenta mapear los valores string del enum a IDs de género
-- Necesitarás ajustar esto según los géneros que tengas en tu tabla genero

-- Ejemplo de mapeo (ajusta según tus datos):
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Novela') WHERE genero = 'NOVELA';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Poesía') WHERE genero = 'POESIA';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Ensayo') WHERE genero = 'ENSAYO';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Ciencia Ficción') WHERE genero = 'CIENCIA_FICCION';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Fantasía') WHERE genero = 'FANTASIA';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Histórico') WHERE genero = 'HISTORICO';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Autoayuda') WHERE genero = 'AUTOAYUDA';
-- UPDATE libro SET genero_id = (SELECT id FROM genero WHERE nombre_genero = 'Infantil') WHERE genero = 'INFANTIL';

-- Paso 3: Eliminar la columna antigua genero
ALTER TABLE libro 
DROP COLUMN genero;

-- Paso 4: Hacer genero_id NOT NULL (después de migrar los datos)
ALTER TABLE libro 
MODIFY COLUMN genero_id INT NOT NULL;

-- Paso 5: Agregar clave foránea (opcional pero recomendado)
ALTER TABLE libro 
ADD CONSTRAINT fk_libro_genero 
FOREIGN KEY (genero_id) REFERENCES genero(id);

-- Verificar la estructura de la tabla
DESCRIBE libro;
