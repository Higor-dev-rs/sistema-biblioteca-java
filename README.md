# Sistema de Biblioteca — console (Java)

Projeto do meu cronograma Java (dez/2026 – mai/2027).
Console, sem framework: cadastro, empréstimo e devolução de livros.

## Status

Em andamento — Fase 1: `Biblioteca` fechada, herança e polimorfismo em prática.

## O que já está pronto

- `Livro`: título, autor, ano e ISBN fixos no construtor; `emprestado` muda só por `emprestar()` / `devolver()`.
- `LivroDigital extends Livro`: com `formato` e `tamanhoMB` próprios.
- `Usuario`: empréstimos só por `pegarEmprestado()` / `devolver()`, limite de 3 livros.
- `Professor extends Usuario`: com `disciplina` própria e limite de 5 livros, por `getLimiteEmprestimos()` com `@Override`.
- `Emprestimo`: devolução em 7 dias, calculada no construtor; a própria classe decide se está atrasado.
- `Biblioteca`: cadastro, busca por título, autor e matrícula, empréstimo e devolução, com 9 casos de teste passando.

## Como rodar

Rodar a classe principal no IntelliJ.