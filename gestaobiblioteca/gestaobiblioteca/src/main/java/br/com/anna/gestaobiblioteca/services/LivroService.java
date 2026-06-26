package br.com.anna.gestaobiblioteca.services;

import java.util.List;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.anna.gestaobiblioteca.exception.ResourceNotFoundException;
import br.com.anna.gestaobiblioteca.model.Livro;
import br.com.anna.gestaobiblioteca.model.StatusLivro;
import br.com.anna.gestaobiblioteca.repository.LivroRepository;

@Service
public class LivroService {

    private static final Logger logger = Logger.getLogger(LivroService.class.getName());


    @Autowired
    private LivroRepository repository;

    @Autowired
    private AutorService autorService;

    @Autowired
    private CategoriaService categoriaService;

    public Livro buscarPorId(Long id) {
        logger.info("Buscando livro por ID!");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Livro> buscarTodas() {
        logger.info("Buscando lista de livros!");
        return repository.findAll();
    }

    public Livro criar(Livro l) {
        logger.info("Criando um novo livro!");
        if (l.getAutor() != null && l.getAutor().getId() != null) {
            l.setAutor(autorService.buscarPorId(l.getAutor().getId()));
        }
        if (l.getCategoria() != null && l.getCategoria().getId() != null) {
            l.setCategoria(categoriaService.buscarPorId(l.getCategoria().getId()));
        }
        if (l.getStatus() == null) {
            l.setStatus(StatusLivro.DISPONIVEL);
        }
        return repository.save(l);
    }

    public Livro atualizar(Livro l) {
        logger.info("Atualizando livro!");
        var entity = buscarPorId(l.getId());
        entity.setTitulo(l.getTitulo());
        entity.setIsbn(l.getIsbn());
        entity.setAnoPublicacao(l.getAnoPublicacao());
        if (l.getStatus() != null) entity.setStatus(l.getStatus());
        if (l.getAutor() != null && l.getAutor().getId() != null) {
            entity.setAutor(autorService.buscarPorId(l.getAutor().getId()));
        }
        if (l.getCategoria() != null && l.getCategoria().getId() != null) {
            entity.setCategoria(categoriaService.buscarPorId(l.getCategoria().getId()));
        }
        return repository.save(entity);
    }

    public void deletar(Long id) {
        logger.info("Deletando livro!");
        repository.delete(buscarPorId(id));
    }

    public Livro salvar(Livro l) {
        logger.info("Salvando livro!");
        return repository.save(l);
    }
}