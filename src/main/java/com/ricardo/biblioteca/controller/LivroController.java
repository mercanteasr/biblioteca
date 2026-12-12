package com.ricardo.biblioteca.controller;


import com.ricardo.biblioteca.dto.LivroRequestDTO;
import com.ricardo.biblioteca.dto.LivroResponseDTO;
import com.ricardo.biblioteca.model.Genero;
import com.ricardo.biblioteca.model.Livro;
import com.ricardo.biblioteca.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {

    private final LivroService livroService;

    public LivroController(LivroService livroService){
        this.livroService = livroService;
    }

    @PostMapping
    public ResponseEntity<LivroResponseDTO> criarLivro(@Valid @RequestBody LivroRequestDTO dto){
        return ResponseEntity.status(201).body(livroService.criar(dto));
    }

    @GetMapping
    public List<LivroResponseDTO> listarLivros(){
        return livroService.listar();
    }

    @PutMapping("/{id}")
    public LivroResponseDTO atualizar(@Valid @RequestBody LivroRequestDTO dto, @PathVariable Long id){
        return livroService.atualizar(dto, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable Long id){
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public LivroResponseDTO buscarIdLivro(@PathVariable Long id){
        return livroService.buscarId(id);
    }

    @GetMapping("/buscar")
    public List<LivroResponseDTO> buscarLivroAutor(@RequestParam String autor){
        return livroService.buscarLivroAutor(autor);
    }

    @GetMapping("/genero")
    public List<LivroResponseDTO> buscarLivroGenero(@RequestParam Genero genero){
        return livroService.buscarLivroGenero(genero);
    }

}
