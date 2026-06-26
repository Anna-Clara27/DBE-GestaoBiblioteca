package br.com.anna.gestaobiblioteca.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class RequisicaoInvalidaException extends RuntimeException{

    public RequisicaoInvalidaException(String msg){ 
        super(msg); 

     }
}