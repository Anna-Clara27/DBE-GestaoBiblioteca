package br.com.anna.gestaobiblioteca.services;

import br.com.anna.gestaobiblioteca.exception.RequisicaoInvalidaException;
import br.com.anna.gestaobiblioteca.exception.ResourceNotFoundException;
import br.com.anna.gestaobiblioteca.model.Emprestimo;
import br.com.anna.gestaobiblioteca.model.Livro;
import br.com.anna.gestaobiblioteca.model.Membro;
import br.com.anna.gestaobiblioteca.model.StatusLivro;
import br.com.anna.gestaobiblioteca.repository.EmprestimoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmprestimoService {

    private static final int LIMITE_EMPRESTIMOS_ATIVOS = 3;

    private static final Logger logger = Logger.getLogger(EmprestimoService.class.getName());

    @Autowired
    private EmprestimoRepository repository;

    @Autowired
    private LivroService livroService;

    @Autowired
    private MembroService membroService;

    public Emprestimo buscarPorId(Long id) {
        logger.info("Buscando emprestimo por ID!");
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nao ha registros para esse ID"));
    }

    public List<Emprestimo> buscarTodas() {
        logger.info("Buscando lista de emprestimos!");
        return repository.findAll();
    }

    public List<Emprestimo> buscarAtivos() {
        logger.info("Buscando emprestimos ativos!");
        return repository.findByDataDevolucaoIsNull();
    }

    public Emprestimo realizarEmprestimo(Long idLivro, Long idMembro) {
        logger.info("Realizando emprestimo!");

        if (idLivro == null || idMembro == null) {
            throw new RequisicaoInvalidaException("idLivro e idMembro sao obrigatorios");
        }

        Livro livro = livroService.buscarPorId(idLivro);
        Membro membro = membroService.buscarPorId(idMembro);

        // Regra 2: livro precisa estar DISPONIVEL
        if (livro.getStatus() != StatusLivro.DISPONIVEL) {
            throw new RequisicaoInvalidaException("Livro nao esta disponivel para emprestimo");
        }

        // Regra 1: limite de 3 emprestimos ativos por membro
        long ativos = repository.countEmprestimosAtivos(membro.getId());
        if (ativos >= LIMITE_EMPRESTIMOS_ATIVOS) {
            throw new RequisicaoInvalidaException(
                    "Membro atingiu o limite de " + LIMITE_EMPRESTIMOS_ATIVOS + " emprestimos ativos");
        }

        Emprestimo e = new Emprestimo();
        e.setLivro(livro);
        e.setMembro(membro);
        e.setDataEmprestimo(LocalDate.now());
        e.setDataDevolucao(null);

        livro.setStatus(StatusLivro.EMPRESTADO);
        livroService.salvar(livro);

        return repository.save(e);
    }

    public Emprestimo devolver(Long idEmprestimo) {
        logger.info("Registrando devolucao!");
        Emprestimo e = buscarPorId(idEmprestimo);

        if (e.getDataDevolucao() != null) {
            throw new RequisicaoInvalidaException("Emprestimo ja foi devolvido");
        }

        e.setDataDevolucao(LocalDate.now());
        Livro livro = e.getLivro();
        livro.setStatus(StatusLivro.DISPONIVEL);
        livroService.salvar(livro);

        return repository.save(e);
    }

    public void deletar(Long id) {
         logger.info("Deletando emprestimo!");
        repository.delete(buscarPorId(id));
    }
}