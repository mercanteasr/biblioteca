package com.ricardo.biblioteca.repository;

import com.ricardo.biblioteca.model.Genero;
import com.ricardo.biblioteca.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findByAutorIgnoreCase(String autor);

    List<Livro> findByGenero(Genero genero);
}
