import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

//Camada de Negócios: Não interage com usuário diretamente.
public class Biblioteca {
    private List<Livro> acervo; // Lista 'acervo' que recebe objetos tipo 'Livro'.

    public Biblioteca() {
        this.acervo = new ArrayList<>();
    }

    public Livro adicionar(Livro livro) throws Exception { // Função retorna 'Livro' e recebe um parâmetro('livro') do
                                                           // tipo 'Livro'.
        if (livro == null) {
            throw new Exception("Livro não pode ser nulo!");
        }

        livro.setTitulo(livro.getTitulo().trim());

        if (livro.getTitulo() == null || livro.getTitulo().isEmpty()) {
            throw new Exception("Título não pode ser nulo!");
        }

        livro.setAutor(livro.getAutor().trim());
        if (livro.getAutor() == null || livro.getAutor().isEmpty()) {
            throw new Exception("Autor não pode ser nulo!");
        }

        int anoAtual = LocalDate.now().getYear();
        if (livro.getPublicacao() < 1800 || livro.getPublicacao() > anoAtual) {
            throw new Exception("Ano de publicação deve estar entre 1800 e" + anoAtual);
        }

        if (livro.getNumeroPaginas() <= 0) {
            throw new Exception("Número de páginas deve ser maior que zero!");
        }

        acervo.add(livro);
        return livro;
    }

    public void remover(Livro livro) throws Exception {
        if (acervo.isEmpty()) {
            throw new Exception("Sem livros para serem excluídos!");
        }
        acervo.remove(livro);
    }

    //Polimorfismo Estático(Sobrecarga de métodos): pesquisar().
    public List<Livro> pesquisar() {
        return acervo;
    }

    public List<Livro> pesquisar(String titulo) {
        return pesquisar(titulo, null);
    }

    public List<Livro> pesquisar(String titulo, String autor) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        for (Livro livro : acervo) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                if (autor == null || livro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                    livrosEncontrados.add(livro);
                }
            }
        }
        return livrosEncontrados;
    }

    public List<Livro> pesquisar(String titulo, int ano1, int ano2) {
        List<Livro> livrosEncontrados = new ArrayList<>();
        for (Livro livro : acervo) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                if (livro.getPublicacao() >= ano1 && livro.getPublicacao() <= ano2) {
                    livrosEncontrados.add(livro);
                }
            }
        } return livrosEncontrados;

    }

}
