package com.trabajo3.libros.repositories;

import com.trabajo3.libros.models.FichaAutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FichaAutorRepository extends JpaRepository<FichaAutor, Integer> {
    FichaAutor findByAutorId(int autorId);

    void deleteByAutorId(int autorId);
}
