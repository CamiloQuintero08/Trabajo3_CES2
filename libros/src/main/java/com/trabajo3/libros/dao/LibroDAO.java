package com.trabajo3.libros.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import com.trabajo3.libros.models.Libro;
import com.trabajo3.libros.util.DAO;

public class LibroDAO implements DAO<Libro> {
    private final List<Libro> libros = new ArrayList<>();
    private final AtomicInteger nextId = new AtomicInteger(1);

    @Override
    public List<Libro> listar() {
        return libros;
    }

    @Override
    public List<Libro> listarPaginado(int page, int size) {
        int offset = (page - 1) * size;
        int end = Math.min(offset + size, libros.size());
        if (offset >= libros.size()) return new ArrayList<>();
        return libros.subList(offset, end);
    }

    @Override
    public void crear(Libro libro) {
        libro.setId(nextId.getAndIncrement());
        libros.add(libro);
    }

    @Override
    public void editar(Libro libro) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getId() == libro.getId()) {
                libros.set(i, libro);
                return;
            }
        }
    }

    @Override
    public void eliminar(int id) {
        libros.removeIf(l -> l.getId() == id);
    }

    @Override
    public Libro buscarPorId(int id) {
        return libros.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }
}
