package com.example.projectBibliotecaa;

public class LivroImpresso extends Livro{

    private String tipoCapa;

    public LivroImpresso(String nome, String autor, int ano, String tipoCapa){
        super(nome, autor, ano);
        this.tipoCapa = tipoCapa;
    }

    public String getTipoCapa() {
        return tipoCapa;
    }

    @Override
    public String getNome() {
        
        return super.getNome();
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
    public void setAno(int ano) {
        
        super.setAno(ano);
    }

    @Override
    public void setAutor(String autor) {
       
        super.setAutor(autor);
    }

    public void setTipoCapa(String tipoCapa) {
        this.tipoCapa = tipoCapa;
    }

    @Override
    public void setNome(String nome) {
        
        super.setNome(nome);
    }

    @Override
    public String mensagemUser() {
        return"livro disponível somente em formato impresso: nome: " + getNome() + ", autor: " + getAutor() + ", ano: " + getAno() + ", tipo da capa: " + getTipoCapa();
        
    }
}
