package com.trabajo3.libros.repositories;

import com.trabajo3.libros.models.FichaAutor;
import com.trabajo3.libros.util.DAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class FichaAutorRepository implements DAO<FichaAutor> {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private final RowMapper<FichaAutor> fichaRowMapper = new RowMapper<FichaAutor>() {
        @Override
        public FichaAutor mapRow(ResultSet rs, int rowNum) throws SQLException {
            FichaAutor ficha = new FichaAutor();
            ficha.setId(rs.getInt("id"));
            ficha.setAutorId(rs.getInt("autor_id"));
            ficha.setSitioWeb(rs.getString("sitio_web"));
            ficha.setBiografiaBreve(rs.getString("biografia_breve"));
            ficha.setAgenciaLiteraria(rs.getString("agencia_literaria"));
            return ficha;
        }
    };

    

    @Override
    public void crear(FichaAutor ficha) {
        String sql = "INSERT INTO ficha_autor (autor_id, sitio_web, biografia_breve, agencia_literaria) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, ficha.getAutorId(), ficha.getSitioWeb(), ficha.getBiografiaBreve(), ficha.getAgenciaLiteraria());
    }

    @Override
    public void editar(FichaAutor ficha) {
        String sql = "UPDATE ficha_autor SET sitio_web=?, biografia_breve=?, agencia_literaria=? WHERE autor_id=?";
        // Importante: Usamos autor_id para editar, garantizando que solo editamos la única ficha del autor.
        jdbcTemplate.update(sql, ficha.getSitioWeb(), ficha.getBiografiaBreve(), ficha.getAgenciaLiteraria(), ficha.getAutorId());
    }

    @Override
    public FichaAutor buscarPorId(int id) {
        String sql = "SELECT * FROM ficha_autor WHERE id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, fichaRowMapper, id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
    
    @Override
    public void eliminar(int id) {
         String sql = "DELETE FROM ficha_autor WHERE id = ?";
         jdbcTemplate.update(sql, id);
    }

 
    public FichaAutor buscarPorAutorId(int autorId) {
        String sql = "SELECT * FROM ficha_autor WHERE autor_id = ?";
        try {
            return jdbcTemplate.queryForObject(sql, fichaRowMapper, autorId);
        } catch (EmptyResultDataAccessException e) {
            // Esto es normal en la relación 1 a 1: o existe o no existe.
            return null;
        }
    }
    

    public void eliminarPorAutorId(int autorId) {
        String sql = "DELETE FROM ficha_autor WHERE autor_id = ?";
        jdbcTemplate.update(sql, autorId);
    }
    
    @Override
    public List<FichaAutor> listar() {
        return jdbcTemplate.query("SELECT * FROM ficha_autor", fichaRowMapper);
    }
    
    @Override
    public List<FichaAutor> listarPaginado(int page, int size) {
        throw new UnsupportedOperationException("La paginación no es necesaria para la tabla de relación 1 a 1.");
    }
}