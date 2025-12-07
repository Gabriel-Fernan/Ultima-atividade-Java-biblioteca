package model;

import java.sql.Date;

public class Locacao{
    private int idLocacao;
    private String cliente;
    private String livro;
    private Date dataLocacao;
    private Date dataDevolucaoPrevista;
    private Date dataDevolucaoRealizada;

    // Getters e Setters
    public int getIdLocacao(){
        return idLocacao;
    }

    public void setIdLocacao(int idLocacao){
        this.idLocacao = idLocacao;
    }
    
    public String getCliente(){
        return cliente;
    }
    
    public void setCliente(String cliente){
        this.cliente = cliente;
    }
    
    public String getLivro(){
        return livro;
    }
    
    public void setLivro(String livro){
        this.livro = livro;
    }
    
    public Date getDataLocacao(){
        return dataLocacao;
    }
    
    public void setDataLocacao(Date dataLocacao){
        this.dataLocacao = dataLocacao;
    }
    
    public Date getDataDevolucaoPrevista(){
        return dataDevolucaoPrevista;
    }
    
    public void setDataDevolucaoPrevista(Date dataDevolucaoPrevista){
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
    
    public Date getDataDevolucaoRealizada(){
        return dataDevolucaoRealizada;
    }
    
    public void setDataDevolucaoRealizada(Date dataDevolucaoRealizada){
        this.dataDevolucaoRealizada = dataDevolucaoRealizada;
    }
}
