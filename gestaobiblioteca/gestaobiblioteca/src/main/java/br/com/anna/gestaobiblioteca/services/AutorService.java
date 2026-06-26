package br.com.anna.gestaobiblioteca.services;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.anna.gestaobiblioteca.exception.ResourceNotFoundException;
import br.com.anna.gestaobiblioteca.model.Autor;
import br.com.anna.gestaobiblioteca.repository.AutorRepository;

@Service
public class AutorService {

    private static final Logger logger = Logger.getLogger(AutorService.class.getName());

    @Autowired
    private  AutorRepository repository;

    public Autor buscarPorId(Long id) {
        logger.info("Buscando autor por ID!");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Autor> buscarTodas() {
        logger.info("Buscando lista de autores!");
        return repository.findAll();
    }

    public Autor criar(Autor a) {
        logger.info("Criando um novo autor!");
        return repository.save(a);
    }

    public Autor atualizar(Autor a) {
        logger.info("Atualizando autor!");
        var entity = buscarPorId(a.getId());
        entity.setNome(a.getNome());
        entity.setNacionalidade(a.getNacionalidade());
        entity.setDataNascimento(a.getDataNascimento());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando autor!");
        repository.delete(buscarPorId(id));
    }
}