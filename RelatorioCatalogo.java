import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class RelatorioCatalogo {
    private final List<Livro> livros;

    public RelatorioCatalogo(List<Livro> livros) {
        this.livros = livros == null ? List.of() : List.copyOf(livros);
    }

    public long contarTotalLivros() {
        return livros.stream().count();
    }

    public double calcularMediaPrecos() {
        return livros.stream()
                .mapToDouble(Livro::getPreco)
                .average()
                .orElse(0.0);
    }

    public double somarPrecosComReduce() {
        return livros.stream()
                .map(Livro::getPreco)
                .reduce(0.0, (acumulador, valor) -> acumulador + valor);
    }

    public Optional<Livro> obterLivroMaisCaro() {
        return livros.stream()
                .max((l1, l2) -> Double.compare(l1.getPreco(), l2.getPreco()));
    }

    public Optional<Livro> obterLivroMaisBarato() {
        return livros.stream()
                .min(Comparator.comparingDouble(Livro::getPreco));
    }

    public List<Livro> filtrarPorAutor(String autor) {
        String termo = autor == null ? "" : autor.trim().toLowerCase();
        return livros.stream()
                .filter(livro -> livro.getAutor().toLowerCase().contains(termo))
                .sorted((a, b) -> a.getTitulo().compareToIgnoreCase(b.getTitulo()))
                .collect(Collectors.toList());
    }

    public List<Livro> filtrarPorIntervaloAno(int anoInicial, int anoFinal) {
        int inicio = Math.min(anoInicial, anoFinal);
        int fim = Math.max(anoInicial, anoFinal);
        return livros.stream()
                .filter(livro -> livro.getAnoPublicacao() >= inicio && livro.getAnoPublicacao() <= fim)
                .sorted(Comparator.comparingInt(Livro::getAnoPublicacao))
                .collect(Collectors.toList());
    }

    public Map<String, Long> contarLivrosPorCategoria() {
        return livros.stream()
                .collect(Collectors.groupingBy(Livro::getCategoria, Collectors.counting()));
    }

    public Map<String, Double> somarValorPorCategoria() {
        return livros.stream()
                .collect(Collectors.groupingBy(
                        Livro::getCategoria,
                        Collectors.reducing(0.0, Livro::getPreco, Double::sum)
                ));
    }

    public String gerarRelatorioFormatado(String filtroAutor, Integer anoInicio, Integer anoFim) {
        StringBuilder sb = new StringBuilder();
        String dataHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));

        sb.append("============================================================\n");
        sb.append("        RELATÓRIO DINÂMICO DO CATÁLOGO DE LIVROS\n");
        sb.append("============================================================\n");
        sb.append("Gerado em: ").append(dataHora).append("\n\n");

        sb.append("--- 1. ESTATÍSTICAS GERAIS ---\n");
        sb.append("Total de livros: ").append(contarTotalLivros()).append("\n");
        sb.append(String.format("Média de preços: R$ %.2f%n", calcularMediaPrecos()));
        sb.append(String.format("Soma total (reduce): R$ %.2f%n", somarPrecosComReduce()));
        sb.append("Livro mais caro: ")
                .append(obterLivroMaisCaro().map(Livro::toString).orElse("Nenhum livro cadastrado"))
                .append("\n");
        sb.append("Livro mais barato: ")
                .append(obterLivroMaisBarato().map(Livro::toString).orElse("Nenhum livro cadastrado"))
                .append("\n\n");

        sb.append("--- 2. QUANTIDADE E VALOR POR CATEGORIA ---\n");
        Map<String, Long> contagemCategoria = contarLivrosPorCategoria();
        Map<String, Double> somaCategoria = somarValorPorCategoria();
        contagemCategoria.keySet().stream()
                .sorted(String::compareToIgnoreCase)
                .forEach(cat -> sb.append(String.format(
                        " - %s: %d livro(s) | Subtotal: R$ %.2f%n",
                        cat,
                        contagemCategoria.getOrDefault(cat, 0L),
                        somaCategoria.getOrDefault(cat, 0.0)
                )));
        sb.append("\n");

        if (filtroAutor != null && !filtroAutor.isBlank()) {
            sb.append("--- 3. FILTRO POR AUTOR ('").append(filtroAutor).append("') ---\n");
            List<Livro> porAutor = filtrarPorAutor(filtroAutor);
            if (porAutor.isEmpty()) {
                sb.append("Nenhum livro encontrado para o autor informado.\n");
            } else {
                porAutor.forEach(l -> sb.append(" - ").append(l).append("\n"));
            }
            sb.append("\n");
        }

        if (anoInicio != null && anoFim != null) {
            sb.append("--- 4. FILTRO POR PERÍODO (").append(anoInicio).append(" a ").append(anoFim).append(") ---\n");
            List<Livro> porAno = filtrarPorIntervaloAno(anoInicio, anoFim);
            if (porAno.isEmpty()) {
                sb.append("Nenhum livro encontrado no intervalo informado.\n");
            } else {
                porAno.forEach(l -> sb.append(" - ").append(l).append("\n"));
            }
            sb.append("\n");
        }

        sb.append("============================================================\n");
        return sb.toString();
    }

    public void exportarRelatorioParaArquivo(String caminhoArquivo, String conteudo) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(caminhoArquivo), StandardCharsets.UTF_8))) {
            writer.write(conteudo);
            writer.flush();
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Caminho inválido para exportar o relatório: " + caminhoArquivo);
        } catch (IOException e) {
            throw new IOException("Erro ao gravar relatório em '" + caminhoArquivo + "': " + e.getMessage(), e);
        }
    }
}