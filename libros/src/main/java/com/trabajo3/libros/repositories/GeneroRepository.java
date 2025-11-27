package com.trabajo3.libros.repositories;

import com.trabajo3.libros.models.Genero;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class GeneroRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ---------- CRUD estándar ----------
    public List<Genero> listar() {
        String sql = "SELECT id, nombre_genero AS nombre, descripcion, publico_objetivo, popularidad_nivel FROM genero";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Genero g = new Genero();
            g.setId(rs.getInt("id"));
            g.setNombre(rs.getString("nombre"));
            g.setDescripcion(rs.getString("descripcion"));
            g.setPublicoObjetivo(rs.getString("publico_objetivo"));
            g.setPopularidadNivel(rs.getInt("popularidad_nivel"));
            return g;
        });
    }

    public void crear(Genero g) {
        String sql = "INSERT INTO genero (nombre_genero, descripcion, publico_objetivo, popularidad_nivel) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, g.getNombre(), g.getDescripcion(), g.getPublicoObjetivo(), g.getPopularidadNivel());
    }

    public Genero buscarPorId(int id) {
        String sql = "SELECT id, nombre_genero AS nombre, descripcion, publico_objetivo, popularidad_nivel FROM genero WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                Genero g = new Genero();
                g.setId(rs.getInt("id"));
                g.setNombre(rs.getString("nombre"));
                g.setDescripcion(rs.getString("descripcion"));
                g.setPublicoObjetivo(rs.getString("publico_objetivo"));
                g.setPopularidadNivel(rs.getInt("popularidad_nivel"));
                return g;
            }, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public void editar(Genero g) {
        String sql = "UPDATE genero SET nombre_genero = ?, descripcion = ?, publico_objetivo = ?, popularidad_nivel = ? WHERE id = ?";
        jdbcTemplate.update(sql, g.getNombre(), g.getDescripcion(), g.getPublicoObjetivo(), g.getPopularidadNivel(), g.getId());
    }

    public void eliminar(int id) {
        // Primero eliminamos las asignaciones con libros
        jdbcTemplate.update("DELETE FROM libro_genero WHERE genero_id = ?", id);
        // Luego eliminamos el género
        jdbcTemplate.update("DELETE FROM genero WHERE id = ?", id);
    }

    // ---------- RELACIÓN N:M CON LIBRO ----------
    public List<Genero> listarGenerosConEstadoLibro(int libroId) {
        String sql = "SELECT g.id, g.nombre_genero AS nombre, g.descripcion, g.publico_objetivo, g.popularidad_nivel, " +
                "CASE WHEN lg.libro_id IS NOT NULL THEN TRUE ELSE FALSE END AS asignado " +
                "FROM genero g LEFT JOIN libro_genero lg ON g.id = lg.genero_id AND lg.libro_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Genero g = new Genero();
            g.setId(rs.getInt("id"));
            g.setNombre(rs.getString("nombre"));
            g.setDescripcion(rs.getString("descripcion"));
            g.setPublicoObjetivo(rs.getString("publico_objetivo"));
            g.setPopularidadNivel(rs.getInt("popularidad_nivel"));
            g.setAsignado(rs.getBoolean("asignado"));
            return g;
        }, libroId);
    }

    public void eliminarAsignacionesLibro(int libroId) {
        jdbcTemplate.update("DELETE FROM libro_genero WHERE libro_id = ?", libroId);
    }

    public void asignarGeneroALibro(int libroId, int generoId) {
        jdbcTemplate.update("INSERT INTO libro_genero (libro_id, genero_id) VALUES (?, ?)", libroId, generoId);
    }

    public List<Integer> obtenerGenerosIdsDeLibro(int libroId) {
        String sql = "SELECT genero_id FROM libro_genero WHERE libro_id = ?";
        return jdbcTemplate.queryForList(sql, Integer.class, libroId);
    }
}
