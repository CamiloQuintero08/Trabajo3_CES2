package com.trabajo3.libros.repositories;

import java.util.List;
import java.util.ArrayList;

import com.trabajo3.libros.models.Libro;
import com.trabajo3.libros.util.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class LibroRepository implements DAO<Libro> {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<Libro> libroRowMapper = new RowMapper<Libro>() {
        @Override
        public Libro mapRow(ResultSet rs, int rowNum) throws SQLException {
            Libro libro = new Libro();
            libro.setId(rs.getInt("id"));
            libro.setTitulo(rs.getString("titulo"));
            libro.setAutorId(rs.getInt("autor_id"));

            // Campos faltantes
            libro.setIsbn(rs.getString("isbn"));
            libro.setNumeroPaginas(rs.getInt("numero_paginas"));
            libro.setFechaPublicacion(rs.getDate("fecha_publicacion").toLocalDate());

            return libro;
        }
    };

    public List<Libro> buscarPorAutorId(int autorId) {
        String sql = """
                    SELECT l.id, l.titulo, l.autor_id, l.isbn, l.numero_paginas, l.fecha_publicacion
                    FROM libro l
                    WHERE l.autor_id = ?
                """;
        List<Libro> libros = jdbcTemplate.query(sql, libroRowMapper, autorId);

        // Cargar géneros para cada libro
        for (Libro libro : libros) {
            cargarGenerosDeLibro(libro);
        }

        return libros;
    }

    @Override
    public List<Libro> listar() {
        List<Libro> libros = jdbcTemplate.query("SELECT * FROM libro", libroRowMapper);

        // Cargar géneros para cada libro
        for (Libro libro : libros) {
            cargarGenerosDeLibro(libro);
        }

        return libros;
    }

    @Override
    public List<Libro> listarPaginado(int page, int size) {
        int offset = (page - 1) * size;
        List<Libro> libros = jdbcTemplate.query("SELECT * FROM libro LIMIT ? OFFSET ?", libroRowMapper, size, offset);

        // Cargar géneros para cada libro
        for (Libro libro : libros) {
            cargarGenerosDeLibro(libro);
        }

        return libros;
    }

    @Override
    public void crear(Libro libro) {
        String sql = """
                    INSERT INTO libro
                    (titulo, autor_id, isbn, numero_paginas, fecha_publicacion)
                    VALUES (?, ?, ?, ?, ?)
                """;

        jdbcTemplate.update(sql,
                libro.getTitulo(),
                libro.getAutorId(),
                libro.getIsbn(),
                libro.getNumeroPaginas(),
                java.sql.Date.valueOf(libro.getFechaPublicacion()));

        // Obtener el ID del libro recién creado
        Integer libroId = jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);

        // Asignar géneros si hay
        if (libro.getGenerosIds() != null && !libro.getGenerosIds().isEmpty()) {
            asignarGeneros(libroId, libro.getGenerosIds());
        }
    }

    @Override
    public Libro buscarPorId(int id) {
        String sql = "SELECT * FROM libro WHERE id = ?";
        try {
            Libro libro = jdbcTemplate.queryForObject(sql, libroRowMapper, id);
            cargarGenerosDeLibro(libro);
            return libro;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void editar(Libro libro) {
        String sql = """
                    UPDATE libro
                    SET titulo=?, isbn=?, numero_paginas=?, fecha_publicacion=?
                    WHERE id=?
                """;

        jdbcTemplate.update(sql,
                libro.getTitulo(),
                libro.getIsbn(),
                libro.getNumeroPaginas(),
                java.sql.Date.valueOf(libro.getFechaPublicacion()),
                libro.getId());

        // Actualizar géneros
        eliminarGenerosDeLibro(libro.getId());
        if (libro.getGenerosIds() != null && !libro.getGenerosIds().isEmpty()) {
            asignarGeneros(libro.getId(), libro.getGenerosIds());
        }
    }

    @Override
    public void eliminar(int id) {
        // Primero eliminar las asignaciones de géneros
        eliminarGenerosDeLibro(id);
        // Luego eliminar el libro
        String sql = "DELETE FROM libro WHERE id=?";
        jdbcTemplate.update(sql, id);
    }

    // --- MÉTODOS AUXILIARES PARA GÉNEROS ---

    private void cargarGenerosDeLibro(Libro libro) {
        String sql = """
                    SELECT g.id, g.nombre_genero
                    FROM genero g
                    INNER JOIN libro_genero lg ON g.id = lg.genero_id
                    WHERE lg.libro_id = ?
                """;

        List<Integer> ids = new ArrayList<>();
        List<String> nombres = new ArrayList<>();

        jdbcTemplate.query(sql, rs -> {
            ids.add(rs.getInt("id"));
            nombres.add(rs.getString("nombre_genero"));
        }, libro.getId());

        libro.setGenerosIds(ids);
        libro.setGenerosNombres(nombres);
    }

    private void asignarGeneros(int libroId, List<Integer> generosIds) {
        String sql = "INSERT INTO libro_genero (libro_id, genero_id) VALUES (?, ?)";
        for (Integer generoId : generosIds) {
            jdbcTemplate.update(sql, libroId, generoId);
        }
    }

    private void eliminarGenerosDeLibro(int libroId) {
        jdbcTemplate.update("DELETE FROM libro_genero WHERE libro_id = ?", libroId);
    }
}
