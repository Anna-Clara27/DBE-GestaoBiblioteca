package br.com.anna.gestaobiblioteca.repository;

import br.com.anna.gestaobiblioteca.model.Membro;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MembroRepository extends JpaRepository<Membro,Long>{

}