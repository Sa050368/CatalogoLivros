import java.io.IOException;
import java.util.List;

public class Main {
    private static final String ARQUIVO_RELATORIO = "relatorio_catalogo.txt";

    public static void main(String[] args) {
        List<Livro> baseLivros = List.of(
                new Livro("978-0134685991", "Effective Java", "Joshua Bloch", "Programação", 2018, 189.90),
                new Livro("978-0132350884", "Clean Code", "Robert C. Martin", "Arquitetura", 2008, 145.00),
                new Livro("978-0134494166", "Clean Architecture", "Robert C. Martin", "Arquitetura", 2017, 174.50),
                new Livro("978-1617294945", "Spring in Action", "Craig Walls", "Programação", 2022, 210.00),
                new Livro("978-0596009205", "Head First Design Patterns", "Eric Freeman", "Padrões", 2004, 129.00)
        );

        RelatorioCatalogo relatorio = new RelatorioCatalogo(baseLivros);
        String textoRelatorio = relatorio.gerarRelatorioFormatado("Martin", 2005, 2020);

        System.out.println(textoRelatorio);

        try {
            relatorio.exportarRelatorioParaArquivo(ARQUIVO_RELATORIO, textoRelatorio);
            System.out.println("Relatório exportado com sucesso para: " + ARQUIVO_RELATORIO);
        } catch (IOException e) {
            System.out.println("Falha ao exportar relatório: " + e.getMessage());
        }
    }
}