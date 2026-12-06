package com.higor.biblioteca.entities;

import java.time.LocalDate;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario, LocalDate dataEmprestimo) {
        if (livro == null) {
            throw new IllegalArgumentException("Livro inválido");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário inválido");
        }
        if (dataEmprestimo == null) {
            throw new IllegalArgumentException("Data inválida");
        }

        dataDevolucao = dataEmprestimo.plusDays(7);

        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
    }

    public boolean estaAtrasado() {
        return LocalDate.now().isAfter(dataDevolucao);
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    @Override
    public String toString() {
        return livro + " - " + usuario + " - " + dataEmprestimo + " - " + dataDevolucao + " - " + estaAtrasado();
    }
}
