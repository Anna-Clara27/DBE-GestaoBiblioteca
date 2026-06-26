package br.com.anna.gestaobiblioteca.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.anna.gestaobiblioteca.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Long>{

}