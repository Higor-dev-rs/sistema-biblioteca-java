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

## Decisões de desenho

- **Limite de empréstimo por método, não por constante:** a constante vale sempre 3 para todo mundo. Com o método `getLimiteEmprestimos()`, cada objeto responde o seu limite, e o `Professor` usa `@Override` para responder 5, mesmo sendo da mesma família do `Usuario`.


- **Getter devolvendo cópia da lista:** a lista é privada para nenhuma outra classe alterá-la por fora. O getter devolve uma cópia, então quem recebe pode olhar, mas não mexe na lista original.


- **Exceção na criação, `false` na recusa:** livro com título vazio é dado inválido, objeto que não deveria nascer, então a criação lança exceção com mensagem para corrigir. Empréstimo recusado é regra esperada, como livro já emprestado ou usuário no limite, então retorna `false` e quem chamou decide o que mostrar.


- **Nenhuma interface forçada:** hoje não existe capacidade compartilhada entre classes sem parentesco na biblioteca. Interface faria sentido se aparecesse, por exemplo, notificação por WhatsApp e por e-mail, duas classes sem parentesco precisando saber notificar.


## Como rodar

Rodar a classe principal no IntelliJ.