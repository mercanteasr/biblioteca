package com.ricardo.biblioteca.service;

import com.ricardo.biblioteca.dto.LivroRequestDTO;
import com.ricardo.biblioteca.dto.LivroResponseDTO;
import com.ricardo.biblioteca.exceptions.RecursoNaoEncontrado;
import com.ricardo.biblioteca.model.Genero;
import com.ricardo.biblioteca.model.Livro;
import com.ricardo.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public List<LivroResponseDTO> listar(){
        List<Livro> livros = livroRepository.findAll();
        List<LivroResponseDTO> listarDTO = new ArrayList<>();

        for(Livro livro : livros){
            listarDTO.add(converterLivroDTO(livro));
        }
        return listarDTO;
    }

    public LivroResponseDTO criar(LivroRequestDTO dto){
        Livro livro = new Livro();
        livro.setTitulo(dto.titulo());
        livro.setGenero(dto.genero());
        livro.setLido(dto.lido());
        livro.setPaginas(dto.paginas());
        livro.setAutor(dto.autor());
        Livro salvo = livroRepository.save(livro);
        return converterLivroDTO(salvo);
    }

    private Livro buscarEntidade(Long id){
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontrado("Livro não encontrado com id " + id));
    }

    public LivroResponseDTO buscarId(Long id){
        Livro livro = buscarEntidade(id);
        return converterLivroDTO(livro);
    }

    public LivroResponseDTO atualizar(LivroRequestDTO dto, Long id){
        Livro  livroExistente = buscarEntidade(id);
        livroExistente.setAutor(dto.autor());
        livroExistente.setPaginas(dto.paginas());
        livroExistente.setLido(dto.lido());
        livroExistente.setTitulo(dto.titulo());
        livroExistente.setGenero(dto.genero());
        Livro salvo = livroRepository.save(livroExistente);
        return converterLivroDTO(salvo);
    }

    public void deletar(Long id){
        Livro livroDel = buscarEntidade(id);
        livroRepository.delete(livroDel);
    }

    private LivroResponseDTO converterLivroDTO(Livro livro){
        return new LivroResponseDTO(livro.getId(), livro.getGenero()
                ,livro.getTitulo() ,livro.getAutor()
                ,livro.getPaginas(), livro.isLido());
    }

    // buscar especifico por atributo
    public List<LivroResponseDTO> buscarLivroAutor(String autor){
        List<Livro> livros = livroRepository.findByAutorIgnoreCase(autor);
        List<LivroResponseDTO> listarDTO = new ArrayList<>();

        for(Livro livro : livros){
            listarDTO.add(converterLivroDTO(livro));
        }
        return listarDTO;
    }

    public List<LivroResponseDTO> buscarLivroGenero(Genero genero){
        List<Livro> livros = livroRepository.findByGenero(genero);
        List<LivroResponseDTO> listarDTO = new ArrayList<>();

        for(Livro livro : livros){
            listarDTO.add(converterLivroDTO(livro));
        }
        return listarDTO;
    }

}
