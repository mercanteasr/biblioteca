package com.ricardo.biblioteca.dto;

import com.ricardo.biblioteca.model.Genero;

public record LivroResponseDTO(
        Long id,
        Genero genero,
        String titulo,
        String autor,
        int paginas,
        boolean lido
) {
}
