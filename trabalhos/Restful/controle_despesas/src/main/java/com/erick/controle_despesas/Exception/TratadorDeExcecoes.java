package com.erick.controle_despesas.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// pega as exceções de todos os Controllers e devolve status mais a mensagem
@RestControllerAdvice
public class TratadorDeExcecoes {

    //se o registro não for encontrado devolve status 404
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<String> tratarNaoEncontrado(RecursoNaoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    //caso alguma regra nao seja valida (campo vazio, email repetido, valor inválido) devolve status 400
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<String> erroRegraNegocio(RegraNegocioException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
