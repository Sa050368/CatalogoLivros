# Catálogo de Livros em Java — Coleções e Exceções

Projeto desenvolvido para a **Atividade Prática 1 — Manipulação Avançada de Coleções e Tratamento de Erros**.

## Estruturas e Recursos Implementados

- `Set<String>` (`HashSet`) para validar e impedir ISBN duplicado antes da inserção.
- `Map<String, Livro>` (`HashMap`) para acesso rápido por ISBN.
- `List<Livro>` (`ArrayList`) para manter a coleção de livros e serialização.
- Exceções personalizadas `LivroJaExisteException` e `LivroNaoEncontradoException`.
- Persistência em arquivo binário com `ObjectOutputStream` e `ObjectInputStream`, tratando `FileNotFoundException` e `IOException`.

## Como Compilar e Executar

```powershell
javac -encoding UTF-8 *.java
java Main