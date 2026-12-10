package com.ricardo.biblioteca.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionLivro {

    @ExceptionHandler(RecursoNaoEncontrado.class)
    public ResponseEntity<String> naoEncontrado(RecursoNaoEncontrado ex){
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(DadosInvalidos.class)
    public ResponseEntity<String> dadosInvalidos(DadosInvalidos di){
        return ResponseEntity.status(400).body(di.getMessage());
    }
}
