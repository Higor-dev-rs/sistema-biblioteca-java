package com.higor.biblioteca.service;

import com.higor.biblioteca.entities.Emprestimo;
import com.higor.biblioteca.entities.Livro;
import com.higor.biblioteca.entities.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Biblioteca {
    private Set<Livro> livros;
    private Set<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.livros = new HashSet<>();
        this.usuarios = new HashSet<>();
        this.emprestimos = new ArrayList<>();
    }

    public boolean cadastrarLivro(Livro livro) {
        if (livros.contains(livro)) {
            return false;
        }
        livros.add(livro);
        return true;
    }

    public boolean cadastrarUsuario(Usuario usuario) {
        if (usuarios.contains(usuario)) {
            return false;
        }
        usuarios.add(usuario);
        return true;
    }

    public List<Livro> getLivros() {
        return new ArrayList<>(this.livros);
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(this.usuarios);
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(this.emprestimos);
    }

    public Livro buscarPorTitulo(String titulo) {
        for (Livro livro : livros) {
            if (!livro.getTitulo().equals(titulo)) {
                continue;
            }
            return livro;
        }
        return null;
    }

    public Usuario buscarPorMatricula(String matricula) {
        for (Usuario usuario : usuarios) {
            if (!usuario.getMatricula().equals(matricula)) {
                continue;
            }
            return usuario;
        }
        return null;
    }

    public Livro buscarPorAutor(String autor) {
        for (Livro livro : livros) {
            if (!livro.getAutor().equals(autor)) {
                continue;
            }
            return livro;
        }
        return null;
    }

    public boolean realizarEmprestimo(Livro livro, Usuario usuario) {
        if (!livros.contains(livro) || !usuarios.contains(usuario)) {
            return false;
        }
        if (livro.isEmprestado()) {
            return false;
        }
        if (usuario.getLivrosEmprestados().size() >= usuario.getLimiteEmprestimos()) {
            return false;
        }
        if (!usuario.pegarEmprestado(livro)) {
            return false;
        }
        Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.now());
        emprestimos.add(emprestimo);
        return true;
    }
    
    public boolean realizarDevolucao(Livro livro, Usuario usuario) {
        if (!livros.contains(livro) || !usuarios.contains(usuario)) {
            return false;
        }
        if (!livro.isEmprestado()) {
            return false;
        }
        if (!usuario.devolver(livro)) {
            return false;
        }
        return true;
    }
}
