# 🧪 Guía de Pruebas - Sistema de Libros y Géneros

## 📋 Pre-requisitos

### 1. Ejecutar Script de Migración

**Abre MySQL Workbench** y ejecuta:

```sql
SOURCE c:/Users/JCRes/OneDrive/Documentos/workspace/libros/libros/src/main/resources/db/migracion_completa.sql;
```

O copia y pega el contenido del archivo `migracion_completa.sql` en MySQL Workbench.

### 2. Verificar que la Aplicación está Corriendo

```bash
# Debería estar corriendo en: http://localhost:8080
```

---

## ✅ Pruebas a Realizar

### Prueba 1: Gestionar Géneros

1. **Ir a la lista de autores**: `http://localhost:8080/autores`
2. **Click en "Gestionar Géneros"** (botón verde)
3. **Verificar que se muestran los géneros** existentes
4. **Crear un nuevo género**:
   - Click en "Crear Nuevo Género" o similar
   - Llenar el formulario:
     - Nombre: "Ciencia Ficción"
     - Descripción: "Historias futuristas y tecnológicas"
     - Público Objetivo: "Adultos"
     - Popularidad: 8
   - Guardar
5. **Verificar que aparece en la lista**

---

### Prueba 2: Crear Libro con Múltiples Géneros

1. **Ir a la lista de autores**: `http://localhost:8080/autores`
2. **Click en "Ver Libros"** de cualquier autor
3. **Click en "+ Nuevo Libro"**
4. **Llenar el formulario**:
   - Título: "1984"
   - ISBN: "978-0451524935"
   - Número de páginas: 328
   - Fecha de publicación: 1949-06-08
   - **Géneros**: Marcar 2 o 3 checkboxes (ej: Ficción, Distopía, Político)
5. **Click en "Guardar"**
6. **Verificar que el libro aparece en la lista** con los géneros separados por comas

---

### Prueba 3: Editar Géneros de un Libro

1. **En la lista de libros**, click en "Editar" de un libro
2. **Verificar que los géneros asignados están marcados** (checkboxes)
3. **Cambiar la selección**:
   - Desmarcar un género
   - Marcar uno nuevo
4. **Guardar**
5. **Verificar que los cambios se reflejan** en la lista

---

### Prueba 4: Libro sin Géneros

1. **Crear un nuevo libro** sin marcar ningún checkbox de género
2. **Guardar**
3. **Verificar que en la lista aparece "Sin género"**

---

### Prueba 5: Eliminar un Género

1. **Ir a "Gestionar Géneros"**
2. **Eliminar un género** que NO esté asignado a ningún libro
3. **Verificar que se elimina correctamente**
4. **(Opcional)** Intentar eliminar un género asignado a un libro
   - Debería eliminarse y quitarse de los libros automáticamente (CASCADE)

---

## 🐛 Problemas Comunes y Soluciones

### Error: "No se puede crear el libro"

**Posibles causas:**
1. No ejecutaste el script de migración
2. La tabla `libro_genero` no existe
3. Hay un error en el `LibroRepository`

**Solución:**
```sql
-- Verificar que existe libro_genero
DESCRIBE libro_genero;

-- Si no existe, ejecutar:
CREATE TABLE libro_genero (
    libro_id INT NOT NULL,
    genero_id INT NOT NULL,
    PRIMARY KEY (libro_id, genero_id),
    FOREIGN KEY (libro_id) REFERENCES libro(id) ON DELETE CASCADE,
    FOREIGN KEY (genero_id) REFERENCES genero(id) ON DELETE CASCADE
);
```

---

### Error: "No aparece el botón Gestionar Géneros"

**Solución:**
- Refresca la página (Ctrl + F5)
- Verifica que `autores/lista.html` tiene el botón

---

### Error: "Los géneros no se guardan"

**Posibles causas:**
1. Los checkboxes no tienen el atributo `name="generosSeleccionados"`
2. El controlador no recibe el parámetro correctamente

**Verificar en el navegador:**
1. Abre las herramientas de desarrollador (F12)
2. Ve a la pestaña "Network"
3. Envía el formulario
4. Verifica que se envían los parámetros `generosSeleccionados`

---

### Error: "No se muestran los géneros en la lista"

**Posibles causas:**
1. El método `getGenerosString()` no existe en `Libro.java`
2. Los géneros no se están cargando en el repositorio

**Verificar en base de datos:**
```sql
SELECT l.id, l.titulo, GROUP_CONCAT(g.nombre_genero) AS generos
FROM libro l
LEFT JOIN libro_genero lg ON l.id = lg.libro_id
LEFT JOIN genero g ON lg.genero_id = g.id
GROUP BY l.id;
```

---

## 📊 Checklist de Funcionalidad

Marca cada item cuando lo hayas probado:

- [ ] Puedo acceder a "Gestionar Géneros" desde la lista de autores
- [ ] Puedo crear nuevos géneros
- [ ] Puedo editar géneros existentes
- [ ] Puedo eliminar géneros
- [ ] Puedo crear un libro con múltiples géneros
- [ ] Los checkboxes se muestran correctamente
- [ ] Los géneros seleccionados se guardan
- [ ] Puedo editar los géneros de un libro existente
- [ ] Los géneros pre-seleccionados aparecen marcados al editar
- [ ] La lista de libros muestra los géneros correctamente
- [ ] Un libro sin géneros muestra "Sin género"
- [ ] Puedo eliminar un libro y sus asignaciones de géneros se eliminan

---

## 🎯 Resultado Esperado

Al completar todas las pruebas, deberías tener:

1. ✅ Varios géneros creados en el sistema
2. ✅ Libros con múltiples géneros asignados
3. ✅ La lista de libros mostrando géneros separados por comas
4. ✅ Capacidad de editar géneros de libros existentes
5. ✅ No hay errores en la consola de la aplicación

---

## 📞 Si algo no funciona

1. **Revisa los logs de la aplicación** en la consola donde corre Spring Boot
2. **Verifica la base de datos** con el script `verificar_estado.sql`
3. **Asegúrate de haber ejecutado** `migracion_completa.sql`
4. **Reinicia la aplicación** después de ejecutar los scripts SQL

---

## 🚀 Siguiente Paso

Una vez que todas las pruebas pasen, el sistema estará completamente funcional con:
- Relación N:M entre Libro y Género
- Sin relación entre Autor y Género
- Interfaz intuitiva con checkboxes
- Gestión completa de géneros desde la UI
