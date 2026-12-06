import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CatalogoLivros {
    private final Map<String, Livro> catalogoPorIsbn = new HashMap<>();
    private final List<Livro> listaLivros = new ArrayList<>();
    private final Set<String> isbnsCadastrados = new HashSet<>();

    public void adicionarLivro(Livro livro) throws LivroJaExisteException {
        if (livro == null || livro.getIsbn() == null || livro.getIsbn().isBlank()) {
            throw new IllegalArgumentException("ISBN inválido.");
        }

        String isbnNormalizado = livro.getIsbn().trim();
        if (isbnsCadastrados.contains(isbnNormalizado) || catalogoPorIsbn.containsKey(isbnNormalizado)) {
            throw new LivroJaExisteException("Já existe um livro cadastrado com o ISBN: " + isbnNormalizado);
        }

        isbnsCadastrados.add(isbnNormalizado);
        catalogoPorIsbn.put(isbnNormalizado, livro);
        listaLivros.add(livro);
    }

    public Livro buscarPorIsbn(String isbn) throws LivroNaoEncontradoException {
        if (isbn == null || isbn.isBlank()) {
            throw new LivroNaoEncontradoException("ISBN informado está vazio.");
        }
        Livro encontrado = catalogoPorIsbn.get(isbn.trim());
        if (encontrado == null) {
            throw new LivroNaoEncontradoException("Livro não encontrado para o ISBN: " + isbn.trim());
        }
        return encontrado;
    }

    public void removerLivro(String isbn) throws LivroNaoEncontradoException {
        Livro livroRemovido = buscarPorIsbn(isbn);
        String isbnChave = livroRemovido.getIsbn();

        catalogoPorIsbn.remove(isbnChave);
        isbnsCadastrados.remove(isbnChave);
        listaLivros.remove(livroRemovido);
    }

    public List<Livro> listarLivros() {
        return new ArrayList<>(listaLivros);
    }

    public void salvarEmArquivo(String caminhoArquivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(caminhoArquivo))) {
            oos.writeObject(listaLivros);
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Caminho ou arquivo não encontrado para salvar: " + caminhoArquivo);
        } catch (IOException e) {
            throw new IOException("Erro de I/O ao salvar o catálogo em '" + caminhoArquivo + "': " + e.getMessage(), e);
        }
    }

    @SuppressWarnings("unchecked")
    public void carregarDeArquivo(String caminhoArquivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(caminhoArquivo))) {
            Object objetoLido = ois.readObject();
            if (!(objetoLido instanceof List<?>)) {
                throw new IOException("Formato de arquivo inválido para catálogo de livros.");
            }

            List<Livro> livrosCarregados = (List<Livro>) objetoLido;
            catalogoPorIsbn.clear();
            listaLivros.clear();
            isbnsCadastrados.clear();

            for (Livro livro : livrosCarregados) {
                try {
                    adicionarLivro(livro);
                } catch (LivroJaExisteException ignored) {
                    // Ignora duplicata eventual no arquivo serializado
                }
            }
        } catch (FileNotFoundException e) {
            throw new FileNotFoundException("Arquivo de catálogo não encontrado: " + caminhoArquivo);
        } catch (IOException e) {
            throw new IOException("Erro de I/O ao carregar o catálogo de '" + caminhoArquivo + "': " + e.getMessage(), e);
        }
    }
}