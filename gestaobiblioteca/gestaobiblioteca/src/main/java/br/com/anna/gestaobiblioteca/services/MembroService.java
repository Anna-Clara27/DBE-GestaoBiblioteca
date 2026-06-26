package br.com.anna.gestaobiblioteca.services;

import br.com.anna.gestaobiblioteca.exception.ResourceNotFoundException;
import br.com.anna.gestaobiblioteca.model.Membro;
import br.com.anna.gestaobiblioteca.repository.MembroRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MembroService {

    private static final Logger logger = Logger.getLogger(MembroService.class.getName());

    @Autowired
    private MembroRepository repository;

    public Membro buscarPorId(Long id) {
        logger.info("Buscando membro por ID!");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Membro> buscarTodas() {
        logger.info("Buscando lista de membros!");
        return repository.findAll();
    }

    public Membro criar(Membro m) {
        logger.info("Criando novo membro!");
        if (m.getDataCadastro() == null) {
            m.setDataCadastro(LocalDate.now());
        }
        return repository.save(m);
    }

    public Membro atualizar(Membro m) {
        logger.info("Atualizando membro!");
        var entity = buscarPorId(m.getId());
        entity.setNome(m.getNome());
        entity.setEndereco(m.getEndereco());
        entity.setTelefone(m.getTelefone());
        entity.setDataCadastro(m.getDataCadastro());
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando membro!");
        repository.delete(buscarPorId(id));
    }
}