import java.io.Serializable;
import java.util.Objects;

public class Livro implements Serializable {
    private static final long serialVersionUID = 2L;

    private final String isbn;
    private final String titulo;
    private final String autor;
    private final String categoria;
    private final int anoPublicacao;
    private final double preco;

    public Livro(String isbn, String titulo, String autor, String categoria, int anoPublicacao, double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        this.isbn = isbn.trim();
        this.titulo = titulo.trim();
        this.autor = autor.trim();
        this.categoria = categoria.trim();
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public double getPreco() {
        return preco;
    }

    @Override
    public String toString() {
        return String.format(
                "ISBN: %s | Título: %s | Autor: %s | Categoria: %s | Ano: %d | Preço: R$ %.2f",
                isbn, titulo, autor, categoria, anoPublicacao, preco
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Livro)) return false;
        Livro livro = (Livro) o;
        return Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}