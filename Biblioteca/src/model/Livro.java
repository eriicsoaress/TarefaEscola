package model;

public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private String isbn;
    private String categoria;
    private int exemplaresDisponiveis;
    private Editora editora;

    public Livro(String titulo, String autor, int anoPublicacao, String isbn, 
                String categoria, int exemplaresDisponiveis, Editora editora) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.isbn = isbn;
        this.categoria = categoria;
        this.exemplaresDisponiveis = exemplaresDisponiveis;
        this.editora = editora;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(int anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getExemplaresDisponiveis() { return exemplaresDisponiveis; }
    public void setExemplaresDisponiveis(int exemplaresDisponiveis) { 
        this.exemplaresDisponiveis = exemplaresDisponiveis; 
    }

    public Editora getEditora() { return editora; }
    public void setEditora(Editora editora) { this.editora = editora; }

    public boolean isDisponivel() {
        return exemplaresDisponiveis > 0;
    }

    public void emprestar() {
        if (exemplaresDisponiveis > 0) {
            exemplaresDisponiveis--;
        }
    }

    public void devolver() {
        exemplaresDisponiveis++;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + anoPublicacao + ") - " + 
               exemplaresDisponiveis + " exemplares disponíveis";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Livro livro = (Livro) obj;
        return isbn != null ? isbn.equals(livro.isbn) : livro.isbn == null;
    }

    @Override
    public int hashCode() {
        return isbn != null ? isbn.hashCode() : 0;
    }
}
