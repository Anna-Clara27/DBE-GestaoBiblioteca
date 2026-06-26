package br.com.anna.gestaobiblioteca.model;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_emprestimo")
public class Emprestimo implements Serializable{

   private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_emprestimo")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_livro")
    private Livro livro;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_membro")
    private Membro membro;

    @Column(name = "data_emprestimo", nullable = false)
    private LocalDate dataEmprestimo;

    @Column(name = "data_devolucao")
    private LocalDate dataDevolucao;

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }
    public Livro getLivro() { 
        return livro; 
    }
    public void setLivro(Livro livro) { 
        this.livro = livro; 
    }
    public Membro getMembro() { 
        return membro; 
    }
    public void setMembro(Membro membro) { 
        this.membro = membro; 
    }
    public LocalDate getDataEmprestimo() { 
        return dataEmprestimo; 
    }
    public void setDataEmprestimo(LocalDate dataEmprestimo) { 
        this.dataEmprestimo = dataEmprestimo; 
    }
    public LocalDate getDataDevolucao() { 
        return dataDevolucao; 
    }
    public void setDataDevolucao(LocalDate dataDevolucao) { 
        this.dataDevolucao = dataDevolucao; 
    }
}