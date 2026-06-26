package br.com.anna.gestaobiblioteca.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.anna.gestaobiblioteca.exception.RequisicaoInvalidaException;
import br.com.anna.gestaobiblioteca.model.Membro;
import br.com.anna.gestaobiblioteca.services.MembroService;
import br.com.anna.gestaobiblioteca.services.ValidaIdService;

@RestController
@RequestMapping("/membros")
public class MembroController {

    @Autowired
    private MembroService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping("/{id}")
    public Membro buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping
    public List<Membro> buscarTodas() {
        return service.buscarTodas();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Membro criar(@RequestBody Membro entity) {
        return service.criar(entity);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Membro atualizar(@RequestBody Membro entity) {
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