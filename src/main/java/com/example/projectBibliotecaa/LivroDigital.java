package com.example.projectBibliotecaa;

public class LivroDigital extends Livro{

    private double tamanho;

    public LivroDigital(String nome, String autor, int ano, double tamanho){
        super(nome, autor, ano);
        this.tamanho = tamanho;
    }

    public double getTamanho() {
        return tamanho;
    }

    @Override
    public String getAutor() {

        return super.getAutor();
    }

    @Override
    public int getAno() {
      
        return super.getAno();
    }

    @Override
    public String getNome() {
        
        return super.getNome();
    }

    @Override
    public void setAno(int ano) {
        
        super.setAno(ano);
    }

    @Override
    public void setAutor(String autor) {
       
        super.setAutor(autor);
    }

    @Override
    public void setNome(String nome) {
        
        super.setNome(nome);
    }

    public void setTamanho(double tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public String mensagemUser() {
        return "livro disponível somente em formato digital: nome: " + getNome() + ", autor: " + getAutor() + ", ano: " + getAno() + ", tamanho: " + getTamanho() + " MB";
        
    }
}
