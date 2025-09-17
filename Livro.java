public class Livro{ // Classe Livro!!!
    private String titulo;
    private String autor;
    private int publicacao;
    private int numeroPaginas;
    
    //Métodos construtores para inicializar atributos + default:
    public Livro(){

    }

    public Livro(String titulo, String autor, int publicacao, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.publicacao = publicacao;
        this.numeroPaginas = numeroPaginas;
    }

    //Getters e Setters(Necessário para variáveis privadas serem usadas!):
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public int getPublicacao() {
        return publicacao;
    }
    public void setPublicacao(int publicacao) {
        this.publicacao = publicacao;
    }
    public int getNumeroPaginas() {
        return numeroPaginas;
    }
    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    @Override //Anotação: Sobreescrever.
    public String toString() {
        return "Título =" + titulo + ", Autor =" + autor + ", Publicação =" + publicacao + ", Nº Págs ="
                + numeroPaginas;
    }

    
}