package br.com.anna.gestaobiblioteca.controller;

import br.com.anna.gestaobiblioteca.model.Categoria;
import br.com.anna.gestaobiblioteca.services.CategoriaService;
import br.com.anna.gestaobiblioteca.services.ValidaIdService;
import br.com.anna.gestaobiblioteca.exception.RequisicaoInvalidaException;


import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

   @Autowired
    private CategoriaService service;

    @Autowired
    private ValidaIdService valida;

    @GetMapping("/{id}")
    public Categoria buscarPorId(@PathVariable String id) {
        if (!valida.validaId(id)) {
            throw new RequisicaoInvalidaException("ID nao e valido");
        }
        return service.buscarPorId(valida.convertToLong(id));
    }

    @GetMapping
    public List<Categoria> buscarTodas() {
        return service.buscarTodas();
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Categoria criar(@RequestBody Categoria entity) {
        return service.criar(entity);
    }

    @PutMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Categoria atualizar(@RequestBody Categoria entity) {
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