package com.higor.biblioteca.entities;

public class LivroDigital extends Livro{
    private String formato;
    private double tamanhoMB;

    public LivroDigital(String titulo, String autor, int ano, String isbn, String formato, double tamanhoMB) {
        super(titulo, autor, ano, isbn);
        this.formato = formato;
        this.tamanhoMB = tamanhoMB;
    }

    public String getFormato() {
        return formato;
    }

    public double getTamanhoMB() {
        return tamanhoMB;
    }

    @Override
    public String toString() {
        return super.toString() + " Formato arquivo: "  + getFormato() + " Tamanho do arquivo " + getTamanhoMB() + " MB";
    }

}
