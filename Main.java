import java.io.IOException;

public class Main {
    private static final String ARQUIVO_CATALOGO = "catalogo_livros.dat";

    public static void main(String[] args) {
        CatalogoLivros catalogo = new CatalogoLivros();

        System.out.println("=== 1. ADICIONANDO LIVROS ===");
        try {
            catalogo.adicionarLivro(new Livro("978-0134685991", "Effective Java", "Joshua Bloch", 2018));
            catalogo.adicionarLivro(new Livro("978-0132350884", "Clean Code", "Robert C. Martin", 2008));
            System.out.println("Livros adicionados com sucesso.");

            System.out.println("\nTentando adicionar ISBN duplicado...");
            catalogo.adicionarLivro(new Livro("978-0134685991", "Duplicado", "Autor", 2020));
        } catch (LivroJaExisteException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }

        System.out.println("\n=== 2. BUSCANDO POR ISBN ===");
        try {
            Livro livro = catalogo.buscarPorIsbn("978-0132350884");
            System.out.println("Encontrado -> " + livro);
            catalogo.buscarPorIsbn("999-0000000000");
        } catch (LivroNaoEncontradoException e) {
            System.out.println("Exceção capturada na busca: " + e.getMessage());
        }

        System.out.println("\n=== 3. SALVANDO E CARREGANDO DO ARQUIVO ===");
        try {
            catalogo.salvarEmArquivo(ARQUIVO_CATALOGO);
            System.out.println("Catálogo salvo em '" + ARQUIVO_CATALOGO + "'.");

            CatalogoLivros novoCatalogo = new CatalogoLivros();
            novoCatalogo.carregarDeArquivo(ARQUIVO_CATALOGO);
            System.out.println("Livros no catálogo recarregado (" + novoCatalogo.listarLivros().size() + "):");
            for (Livro item : novoCatalogo.listarLivros()) {
                System.out.println(" - " + item);
            }

            novoCatalogo.carregarDeArquivo("arquivo_inexistente.dat");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Exceção de arquivo capturada: " + e.getMessage());
        }

        System.out.println("\n=== 4. REMOVENDO LIVRO ===");
        try {
            catalogo.removerLivro("978-0132350884");
            System.out.println("Livro removido com sucesso.");
            catalogo.removerLivro("978-0132350884");
        } catch (LivroNaoEncontradoException e) {
            System.out.println("Exceção capturada na remoção: " + e.getMessage());
        }
    }
}