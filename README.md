# Relatórios de Catálogo com Streams e Lambda em Java

Projeto da **Atividade Prática 2 — Streams e Lambda para Relatórios de Dados**.

## Recursos Implementados

- Estatísticas com `Stream`: total de livros, média de preços, soma com `reduce` e livros mais/menos caros.
- Filtros e ordenação com expressões lambda (`filter`, `sorted`, `Comparator`).
- Agrupamento e sumarização por categoria com `Collectors.groupingBy`, `counting` e `reducing`.
- Geração de relatório formatado e exportação em UTF-8 para arquivo `.txt`.

## Como Compilar e Executar

```powershell
javac -encoding UTF-8 *.java
java Main