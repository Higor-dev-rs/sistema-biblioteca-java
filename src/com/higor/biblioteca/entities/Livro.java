package com.higor.biblioteca.entities;

import java.util.Objects;

public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private String isbn;
    private boolean emprestado;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Livro livro = (Livro) o;
        return Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(isbn);
    }

    public Livro (String titulo, String autor, int ano, String isbn) {

        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título não pode está vazio! ");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do autor não pode está vazio! ");
        }
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN não pode ser vazio! ");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.isbn = isbn;
        this.emprestado = false;
    }

    public boolean emprestar() {
        if (emprestado) {
            return false;
        }
        emprestado = true;
        return true;
    }

    public void devolver() {
        emprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isEmprestado() {
        return emprestado;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + "(" + ano + ") - ISBN: " + isbn + " - emprestado: " + emprestado;
    }
}
