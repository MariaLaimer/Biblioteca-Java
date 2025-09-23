public final class LivroDigital extends Livro { // LivroDigital é uma 'extensão' de Livro.
    private String formatoArquivo;
    private double tamanhoArquivo;

    // Métodos construtores, que servem para inicializar atributos + default:
    public LivroDigital() {

    }

    public LivroDigital(String titulo, String autor, int publicacao, int numeroPaginas,
            String formatoArquivo, double tamanhoArquivo) {
        super(titulo, autor, publicacao, numeroPaginas);
        
        //this.setTitulo(titulo); --> Livro Digital herda os atributos do Livro.
        //this.setAutor(autor);
        //this.setPublicacao(publicacao);
        //this.setNumeroPaginas(numeroPaginas);
        this.formatoArquivo = formatoArquivo;
        this.tamanhoArquivo = tamanhoArquivo;
    }

    public String getFormatoArquivo() {
        return formatoArquivo;
    }

    public void setFormatoArquivo(String formatoArquivo) {
        this.formatoArquivo = formatoArquivo;
    }

    public double getTamanhoArquivo() {
        return tamanhoArquivo;
    }

    public void setTamanhoArquivo(double tamanhoArquivo) {
        this.tamanhoArquivo = tamanhoArquivo;
    }

    // Polimorfismo Dinâmico (Sobreescrita de método): @Override.
    @Override // Anotação: Sobreescrever. --> Opcional, mas auxilia caso for sobreescrito de
              // forma errada.
    public String toString() {
        String dadosLivro = super.toString(); // 'super' é bom porque caso precise fazer alguma mudança, não precisa ser
                                              // modificado em todos várias vezes.
        return dadosLivro + ", Formato Arquivo = " + this.getFormatoArquivo() + ", Tamanho Arquivo = "
                + this.getTamanhoArquivo(); // Os parâmetros criados nesse file podem ser acessados via direta, mas eu
                                            // fiz tudo de maneira get().
    }

    @Override
    public String getTipoLivro() {
        return "Digital";
    }
}
