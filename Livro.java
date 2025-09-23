import java.time.LocalDate;

public abstract class Livro { // Classe Abstrata(base), ou seja, não pode ser instanciada(não pode ser usada
                              // para criar um objeto), apenas herdada.
    private String titulo;
    private String autor;
    private int publicacao;
    private int numeroPaginas;

    // Métodos construtores para inicializar atributos + default:
    public Livro() {

    }

    public Livro(String titulo, String autor, int publicacao, int numeroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.publicacao = publicacao;
        this.numeroPaginas = numeroPaginas;
    }

    // Getters e Setters(Necessário para variáveis privadas serem usadas!):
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

    @Override // Anotação: Sobreescrever.
    public String toString() {
        return "Tipo = " + getTipoLivro() + ", Título = " + titulo + ", Autor = " + autor + ", Publicação = "
                + publicacao + " (" + calcularTempoPublicacao() + " anos)" + ", Nº Págs = " + numeroPaginas;
    }

    public final int calcularTempoPublicacao() { // Métodos finais não podem ser sobreescritos!
        int anoAtual = LocalDate.now().getYear();
        return anoAtual - this.getPublicacao();
    }

    public abstract String getTipoLivro(); // Todas subclasses(LivroDigital/LivroFisico) da classe base(Livro) hão de
                                           // ter esse método. Isso só pode ser deeclarado em uma classe Abstrata.
}