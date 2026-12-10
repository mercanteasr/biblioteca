package com.ricardo.biblioteca.controller;


import com.ricardo.biblioteca.model.Livro;
import com.ricardo.biblioteca.service.LivroService;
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
    public ResponseEntity<Livro> criarLivro(@RequestBody Livro livro){
        return ResponseEntity.status(201).body(livroService.criar(livro));
    }

    @GetMapping
    public List<Livro> listarLivros(){
        return livroService.listar();
    }

    @PutMapping("/{id}")
    public Livro atualizar(@RequestBody Livro livro, @PathVariable Long id){
        return livroService.atualizar(livro, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable Long id){
        livroService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public Livro buscarIdLivro(@PathVariable Long id){
        return livroService.buscarId(id);
    }

    @GetMapping("/buscar")
    public List<Livro> buscarLivroAutor(@RequestParam String autor){
        return livroService.buscarLivroAutor(autor);
    }

}
