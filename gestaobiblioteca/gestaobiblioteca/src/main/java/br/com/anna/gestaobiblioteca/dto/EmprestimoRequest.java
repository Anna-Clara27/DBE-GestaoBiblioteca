package br.com.anna.gestaobiblioteca.dto;

public class EmprestimoRequest {

    private Long idLivro;
    private Long idMembro;

    public Long getIdLivro() { 
        return idLivro; 
    }
    public void setIdLivro(Long idLivro) { 
        this.idLivro = idLivro; 
    }
    public Long getIdMembro() { 
        return idMembro; 
    }
    public void setIdMembro(Long idMembro) { 
        this.idMembro = idMembro; 
    }
}