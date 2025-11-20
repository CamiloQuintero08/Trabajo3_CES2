package com.trabajo3.libros.util;

import java.util.List;


public interface DAO<T> {

    List<T> listar();

    List<T> listarPaginado(int page, int size);

    void crear(T t);

    void editar(T t);

    void eliminar(int id);

    T buscarPorId(int id);
}