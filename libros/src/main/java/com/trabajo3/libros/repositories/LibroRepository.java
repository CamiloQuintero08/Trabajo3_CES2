package com.trabajo3.libros.repositories;

import java.util.List;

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
            libro.setGenero(rs.getString("genero"));
            libro.setAutorId(rs.getInt("autor_id"));
            
            // Campos faltantes
            libro.setIsbn(rs.getString("isbn"));
            libro.setNumeroPaginas(rs.getInt("numero_paginas"));
            libro.setFechaPublicacion(rs.getDate("fecha_publicacion").toLocalDate());

            return libro;
        }
    };

    public List<Libro> buscarPorAutorId(int autorId) {
        String sql = "SELECT * FROM libro WHERE autor_id = ?";
        return jdbcTemplate.query(sql, libroRowMapper, autorId);
    }

    @Override
    public List<Libro> listar() {
        return jdbcTemplate.query("SELECT * FROM libro", libroRowMapper);
    }

    @Override
    public List<Libro> listarPaginado(int page, int size) {
        int offset = (page - 1) * size;
        return jdbcTemplate.query("SELECT * FROM libro LIMIT ? OFFSET ?", libroRowMapper, size, offset);
    }

    @Override
    public void crear(Libro libro) {
        String sql = """
            INSERT INTO libro 
            (titulo, genero, autor_id, isbn, numero_paginas, fecha_publicacion) 
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        jdbcTemplate.update(sql,
            libro.getTitulo(),
            libro.getGenero(),
            libro.getAutorId(),
            libro.getIsbn(),
            libro.getNumeroPaginas(),
            java.sql.Date.valueOf(libro.getFechaPublicacion())
        );
    }

    @Override
    public Libro buscarPorId(int id) {
        String sql = "SELECT * FROM libro WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, libroRowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void editar(Libro libro) {
        String sql = """
            UPDATE libro 
            SET titulo=?, genero=?, isbn=?, numero_paginas=?, fecha_publicacion=? 
            WHERE id=?
        """;

        jdbcTemplate.update(sql,
            libro.getTitulo(),
            libro.getGenero(),
            libro.getIsbn(),
            libro.getNumeroPaginas(),
            java.sql.Date.valueOf(libro.getFechaPublicacion()),
            libro.getId()
        );
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM libro WHERE id=?";
        jdbcTemplate.update(sql, id);
    }
}

