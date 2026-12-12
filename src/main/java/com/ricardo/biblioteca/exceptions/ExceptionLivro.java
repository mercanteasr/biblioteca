package com.ricardo.biblioteca.exceptions;

import jakarta.annotation.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.Method;
import java.util.Optional;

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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> dadosNaoValidados(MethodArgumentNotValidException manve){
        return ResponseEntity.status(400).body(manve.getBindingResult().getFieldError().getDefaultMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<String> generoNaoExiste(HttpMessageNotReadableException hmnre){
        return ResponseEntity.status(500).body(hmnre.getMessage());
    }
}
