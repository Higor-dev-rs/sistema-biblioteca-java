package com.higor.biblioteca.service;

import com.higor.biblioteca.entities.Emprestimo;
import com.higor.biblioteca.entities.Livro;
import com.higor.biblioteca.entities.Usuario;

import java.time.LocalDate;
import java.util.*;

public class Biblioteca {
    private Map<String, Livro> livros;
    private Map<String, Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        this.livros = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.emprestimos = new ArrayList<>();
    }

    public boolean cadastrarLivro(Livro livro) {
        if (livro == null || livro.getIsbn() == null) {
            return false;
        }
        return livros.putIfAbsent(livro.getIsbn(), livro) == null;
    }

    public boolean cadastrarUsuario(Usuario usuario) {
        if (usuario == null || usuario.getMatricula() == null) {
            return false;
        }
        return usuarios.putIfAbsent(usuario.getMatricula(), usuario) == null;
    }

    public List<Livro> getLivros() {
        return new ArrayList<>(livros.values());
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(this.emprestimos);
    }

    public Livro buscarPorTitulo(String titulo) {
        for (Livro livro : livros.values()) {
            if (!livro.getTitulo().equals(titulo)) {
                continue;
            }
            return livro;
        }
        return null;
    }

    public Usuario buscarPorMatricula(String matricula) {
        for (Usuario usuario : usuarios.values()) {
            if (!usuario.getMatricula().equals(matricula)) {
                continue;
            }
            return usuario;
        }
        return null;
    }

    public Livro buscarPorAutor(String autor) {
        for (Livro livro : livros.values()) {
            if (!livro.getAutor().equals(autor)) {
                continue;
            }
            return livro;
        }
        return null;
    }

    public boolean realizarEmprestimo(Livro livro, Usuario usuario) {
        if (livro == null || usuario == null) {
            return false;
        }
        if (!livros.containsKey(livro.getIsbn()) || !usuarios.containsKey(usuario.getMatricula())) {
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
        if (livro == null || usuario == null) {
            return false;
        }
        if (!livros.containsKey(livro.getIsbn()) || !usuarios.containsKey(usuario.getMatricula())) {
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

    public Livro buscaPorIsbn(String isbn) {
        return livros.get(isbn);
    }

    public List<Livro> listaOrdenadaTitulo() {
        List<Livro> livrosOrdenados = new ArrayList<>(getLivros());
        livrosOrdenados.sort(Comparator.comparing(Livro::getTitulo));
        return livrosOrdenados;
    }
}
