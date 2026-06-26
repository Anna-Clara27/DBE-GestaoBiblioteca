package br.com.anna.gestaobiblioteca.services;

import br.com.anna.gestaobiblioteca.exception.ResourceNotFoundException;
import br.com.anna.gestaobiblioteca.model.Categoria;
import br.com.anna.gestaobiblioteca.repository.CategoriaRepository;

import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

 private static final Logger logger = Logger.getLogger(CategoriaService.class.getName());

    @Autowired
    private CategoriaRepository repository;

    public Categoria buscarPorId(Long id) {
        logger.info("Buscando categoria por ID!");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Categoria> buscarTodas() {
        logger.info("Buscando lista de categorias!");
        return repository.findAll();
    }

    public Categoria criar(Categoria c) {
        logger.info("Criando nova categoria!");
        return repository.save(c);
    }

    public Categoria atualizar(Categoria c) {
        logger.info("Atualizando categoria!");
        var entity = buscarPorId(c.getId());
        entity.setNome(c.getNome());
        entity.setDescricao(c.getDescricao());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando categoria!");
        repository.delete(buscarPorId(id));
    }
}