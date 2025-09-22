public final class LivroFisico extends Livro { // Classe Final(Não pode ser herdada).
    private int numeroExemplares;
    private String dimensoes;

    public LivroFisico() {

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

    // Não é necessário escrever um método como Final em uma Classe que já é Final.
    // Se ela é final, ninguém vai querer herdar/sobreescrever nada dela!!!

    @Override // Anotação: Sobreescrever.
    public String toString() {
        String dadosLivro = super.toString();
        return dadosLivro + ", Nº Exemplares = " + this.getNumeroExemplares() + ", Dimensões: " + this.getDimensoes();
    }

    @Override
    public String getTipoLivro() {
        return "Livro Físico";
    }
}
