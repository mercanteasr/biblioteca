package com.ricardo.biblioteca.dto;

import com.ricardo.biblioteca.model.Genero;
import com.ricardo.biblioteca.model.Livro;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record LivroRequestDTO(
        @NotNull(message = "Genero não pode ser nulo")
        Genero genero,
        @NotBlank(message = "Titulo não pode ser nulo")
        String titulo,
        @NotBlank(message = "Autor não pode ser nulo")
        String autor,
        @Positive(message = "O livro precisa ter pelo menos 1 página")
        int paginas,
        boolean lido
        ) {

}
