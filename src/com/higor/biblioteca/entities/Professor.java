package com.higor.biblioteca.entities;

public class Professor extends Usuario{
    public static final int LIMITE_EMPRESTIMOS = 5;

    private String disciplina;

    public Professor(String nome, String matricula, String disciplina) {
        super(nome, matricula);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }

    @Override
    public int getLimiteEmprestimos() {
        return LIMITE_EMPRESTIMOS;
    }



}
