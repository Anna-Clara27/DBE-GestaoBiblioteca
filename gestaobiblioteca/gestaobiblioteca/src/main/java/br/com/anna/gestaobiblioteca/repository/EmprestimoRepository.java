package br.com.anna.gestaobiblioteca.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.anna.gestaobiblioteca.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo,Long>{

    List<Emprestimo> findByDataDevolucaoIsNull();
    @Query("SELECT COUNT(e) FROM Emprestimo e WHERE e.membro.id = :idMembro AND e.dataDevolucao IS NULL")
    long countEmprestimosAtivos(@Param("idMembro") Long idMembro);
}