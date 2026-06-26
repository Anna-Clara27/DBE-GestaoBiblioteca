package br.com.anna.gestaobiblioteca.repository;

import br.com.anna.gestaobiblioteca.model.Livro;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro,Long>{

}