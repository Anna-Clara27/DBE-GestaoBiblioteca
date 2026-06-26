package br.com.anna.gestaobiblioteca.controller;


import br.com.anna.gestaobiblioteca.services.EmprestimoService;
import br.com.anna.gestaobiblioteca.services.ValidaIdService;
import br.com.anna.gestaobiblioteca.model.Emprestimo;
import br.com.anna.gestaobiblioteca.dto.EmprestimoRequest;
import br.com.anna.gestaobiblioteca.exception.RequisicaoInvalidaException;

import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

     @Autowired
    private EmprestimoService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping
    public List<Emprestimo> buscarTodas() {
        return service.buscarTodas();
    }

    @GetMapping("/ativos")
    public List<Emprestimo> buscarAtivos() {
        return service.buscarAtivos();
    }

    @GetMapping("/{id}")
    public Emprestimo buscarPorId(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }
        return service.buscarPorId(valida.convertToLong(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Emprestimo realizar(@RequestBody EmprestimoRequest req) {
        if (req == null) {
            throw new RequisicaoInvalidaException("Corpo da requisicao invalido");
        }
        return service.realizarEmprestimo(req.getIdLivro(), req.getIdMembro());
    }

    @PutMapping("/{id}/devolver")
    public Emprestimo devolver(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }
        return service.devolver(valida.convertToLong(id));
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