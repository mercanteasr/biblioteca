package com.ricardo.biblioteca.service;


import com.ricardo.biblioteca.exceptions.DadosInvalidos;
import com.ricardo.biblioteca.exceptions.RecursoNaoEncontrado;
import com.ricardo.biblioteca.model.Livro;
import com.ricardo.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public Livro criar(Livro livro){
        validarLivro(livro);
        livroRepository.save(livro);
        return livro;
    }

    public List<Livro> listar(){
        return livroRepository.findAll();
    }

    public Livro buscarId(Long id){
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Livro com Id "+ id +" não encontrado!"));
    }

    public Livro atualizar(Livro novosDados, Long id){
        Livro livroExistente = buscarId(id);
        validarLivro(novosDados);
        livroExistente.setAutor(novosDados.getAutor());
        livroExistente.setPaginas(novosDados.getPaginas());
        livroExistente.setLido(novosDados.isLido());
        livroExistente.setTitulo(novosDados.getTitulo());
        livroRepository.save(livroExistente);
        return livroExistente;
    }

    public void deletar(Long id){
        Livro livroDel = buscarId(id);
        livroRepository.delete(livroDel);
    }

    private void validarLivro(Livro livro){
        if(livro.getPaginas() <= 0){
            throw new DadosInvalidos("O livro precisa ter pelo menos 1 página");
        }
    }

    public List<Livro> buscarLivroAutor(String autor){
        return livroRepository.findByAutorIgnoreCase(autor);
    }
}
