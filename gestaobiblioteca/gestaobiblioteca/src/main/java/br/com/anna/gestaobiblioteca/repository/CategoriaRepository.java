package br.com.anna.gestaobiblioteca.repository;

import br.com.anna.gestaobiblioteca.model.Categoria;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

}