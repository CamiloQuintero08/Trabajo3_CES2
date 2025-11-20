package com.trabajo3.libros.repositories;

import java.util.List;
import com.trabajo3.libros.models.Autor;
import com.trabajo3.libros.models.CategoriaAutor; 
import com.trabajo3.libros.util.DAO; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;


@Repository
public class AutorRepository implements DAO<Autor> {

    @Autowired
    private JdbcTemplate jdbcTemplate;


    private final RowMapper<Autor> autorRowMapper = new RowMapper<Autor>() {
        @Override
        public Autor mapRow(ResultSet rs, int rowNum) throws SQLException {
            Autor autor = new Autor();
            autor.setId(rs.getInt("id"));
            autor.setNombreCompleto(rs.getString("nombre_completo"));
            autor.setEmailContacto(rs.getString("email_contacto"));
        
            autor.setCategoria(CategoriaAutor.valueOf(rs.getString("categoria")));
            autor.setFechaNacimiento(rs.getDate("fecha_nacimiento").toLocalDate());
            return autor;
        }
    };

    @Override
    public List<Autor> listar() {
        String sql = "SELECT * FROM autor";
        return jdbcTemplate.query(sql, autorRowMapper);
    }


    @Override
    public List<Autor> listarPaginado(int page, int size) {
        String sql = "SELECT * FROM autor LIMIT ? OFFSET ?";
        int offset = (page - 1) * size;
        return jdbcTemplate.query(sql, autorRowMapper, size, offset);
    }

    @Override
    public void crear(Autor autor) {
        String sql = "INSERT INTO autor (nombre_completo, email_contacto, categoria, fecha_nacimiento) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, 
            autor.getNombreCompleto(), 
            autor.getEmailContacto(), 
            autor.getCategoria().name(), 
            autor.getFechaNacimiento()
        );
    }

    @Override
    public Autor buscarPorId(int id) {
        String sql = "SELECT * FROM autor WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, autorRowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public void editar(Autor autor) {
        String sql = "UPDATE autor SET nombre_completo=?, email_contacto=?, categoria=?, fecha_nacimiento=? WHERE id=?";
        jdbcTemplate.update(sql, 
            autor.getNombreCompleto(), 
            autor.getEmailContacto(), 
            autor.getCategoria().name(),
            autor.getFechaNacimiento(),
            autor.getId()
        );
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM autor WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}