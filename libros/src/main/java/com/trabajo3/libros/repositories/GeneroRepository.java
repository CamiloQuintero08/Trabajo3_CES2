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

    // --- CRUD ESTÁNDAR ---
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
        String sql = "UPDATE genero SET nombre_genero=?, descripcion=?, publico_objetivo=?, popularidad_nivel=? WHERE id=?";
        jdbcTemplate.update(sql, g.getNombre(), g.getDescripcion(), g.getPublicoObjetivo(), g.getPopularidadNivel(), g.getId());
    }

    public void eliminar(int id) {
        jdbcTemplate.update("DELETE FROM autor_genero WHERE genero_id = ?", id);
        jdbcTemplate.update("DELETE FROM genero WHERE id = ?", id);
    }

    // --- RELACIÓN N:M CON AUTOR ---
    public List<Genero> listarGenerosConEstado(int autorId) {
        String sql =
            "SELECT g.id, g.nombre_genero AS nombre, g.descripcion, g.publico_objetivo, g.popularidad_nivel, " +
            "CASE WHEN ag.autor_id IS NOT NULL THEN TRUE ELSE FALSE END AS asignado " +
            "FROM genero g " +
            "LEFT JOIN autor_genero ag ON g.id = ag.genero_id AND ag.autor_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Genero g = new Genero();
            g.setId(rs.getInt("id"));
            g.setNombre(rs.getString("nombre"));
            g.setDescripcion(rs.getString("descripcion"));
            g.setPublicoObjetivo(rs.getString("publico_objetivo"));
            g.setPopularidadNivel(rs.getInt("popularidad_nivel"));
            g.setAsignado(rs.getBoolean("asignado"));
            return g;
        }, autorId);
    }

    public void eliminarAsignaciones(int autorId) {
        jdbcTemplate.update("DELETE FROM autor_genero WHERE autor_id = ?", autorId);
    }

    public void asignarGenero(int autorId, int generoId) {
        jdbcTemplate.update("INSERT INTO autor_genero (autor_id, genero_id) VALUES (?, ?)", autorId, generoId);
    }
}
