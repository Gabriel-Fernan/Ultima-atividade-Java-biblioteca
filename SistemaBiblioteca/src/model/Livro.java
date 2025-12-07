package model;

public class Livro{
    private int idLivro;
    private String titulo;
    private String autor;
    private int ano_publicacao;
    private boolean disponivel;

    // Getters e Setters
    public int getIdLivro(){
        return idLivro;
    }

    public void setIdLivro(int idLivro){
        this.idLivro = idLivro;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getAutor(){
        return autor;
    }

    public void setAutor(String autor){
        this.autor = autor;
    }

    public int getAnoPublicacao(){
        return ano_publicacao;
    }

    public void setAnoPublicacao(int ano_publicacao){
        this.ano_publicacao = ano_publicacao;
    }

    public boolean isDisponivel(){
        return disponivel;
    }

    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }
}