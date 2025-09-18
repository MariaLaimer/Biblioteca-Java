public class LivroFisico extends Livro {
    private int numeroExemplares;
    private String dimensoes;

    public LivroFisico(){

    }

    public LivroFisico(String titulo, String autor, int publicacao, int numeroPaginas, int numeroExemplares,
            String dimensoes) {
        super(titulo, autor, publicacao, numeroPaginas);
        this.numeroExemplares = numeroExemplares;
        this.dimensoes = dimensoes;
    }

    public int getNumeroExemplares() {
        return numeroExemplares;
    }

    public void setNumeroExemplares(int numeroExemplares) {
        this.numeroExemplares = numeroExemplares;
    }

    public String getDimensoes() {
        return dimensoes;
    }

    public void setDimensoes(String dimensoes) {
        this.dimensoes = dimensoes;
    }

    @Override // Anotação: Sobreescrever.
    public String toString() {
        String dadosLivro = super.toString();
        return dadosLivro + ", Nº Exemplares = " + this.getNumeroExemplares() + ", Dimensões: " + this.getDimensoes();
    }
}
