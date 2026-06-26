package br.com.anna.gestaobiblioteca.controller;

import br.com.anna.gestaobiblioteca.exception.RequisicaoInvalidaException;
import br.com.anna.gestaobiblioteca.model.Livro;
import br.com.anna.gestaobiblioteca.services.LivroService;
import br.com.anna.gestaobiblioteca.services.ValidaIdService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }
        return service.buscarPorId(valida.convertToLong(id));
    }

    @GetMapping
    public List<Livro> buscarTodas() {
        return service.buscarTodas();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Livro criar(@RequestBody Livro entity) {
        return service.criar(entity);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Livro atualizar(@RequestBody Livro entity) {
        return service.atualizar(entity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }
        service.deletar(valida.convertToLong(id));
        return ResponseEntity.noContent().build();
    }
}