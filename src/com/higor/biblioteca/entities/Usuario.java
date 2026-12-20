package com.higor.biblioteca.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {
    public static final int LIMITE_EMPRESTIMOS = 3;

    private String nome;
    private String matricula;
    private List<Livro> livrosEmprestados;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Usuario)) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(matricula, usuario.matricula);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(matricula);
    }

    public Usuario(String nome, String matricula) {

        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("É necessário preencher um nome válido");
        }
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new IllegalArgumentException("É necessário uma matrícula válida");
        }

        this.nome = nome;
        this.matricula = matricula;
        this.livrosEmprestados = new ArrayList<>();
    }

    public boolean pegarEmprestado(Livro livro) {
        if (livrosEmprestados.size() >= getLimiteEmprestimos()) {
            return false;
        }
        if (!livro.emprestar()) {
            return false;
        }
        return livrosEmprestados.add(livro);
    }

    public boolean devolver(Livro livro) {
        if (!livrosEmprestados.contains(livro)){
            return false;
        }
        livrosEmprestados.remove(livro);
        livro.devolver();
        return true;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public List<Livro> getLivrosEmprestados() {
        return new ArrayList<>(livrosEmprestados);
    }

    public int getLimiteEmprestimos() {
        return LIMITE_EMPRESTIMOS;
    }

    @Override
    public String toString() {
        return nome + " - " + matricula;
    }
}
