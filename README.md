# Sistema de Biblioteca — console (Java)

Projeto da Semana 1 do meu cronograma Java (dez/2026 – mai/2027).
Console, sem framework: cadastro e empréstimo de livros.

## Status
Em andamento — Semana 1: `Livro` implementado e testado.

## O que já está decidido (modelagem)
- `Livro`: ISBN, título, autor e ano fixos no construtor, só getter.
  `emprestado` muda só por `emprestar()` / `devolver()`, sem setter.
- `Usuario`: lista de empréstimos só por `pegarEmprestado()` / `devolver()`,
  limite de 3 livros como constante da classe.
- `Emprestimo`: data de devolução = data do empréstimo + 7 dias,
  calculada no construtor; a própria classe decide se está atrasado.

## Como rodar
javac *.java && java Main