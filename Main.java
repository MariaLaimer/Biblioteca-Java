import java.util.Scanner;
import java.util.List;

public class Main {
    //Dependências:
    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        String menu = """
                === Sistema Biblioteca ===
                Escolha uma das opções abaixo:
                1 - Adicionar Livro.
                2 - Listar Acervo.
                0 - Sair.
                """;
                int opcao;
                do {
                    System.out.print(menu);
                    opcao = Input.scanInt("Digite sua escolha: ", scan);
                    switch (opcao) {
                        case 1:
                            cadastrarLivro();
                            System.out.println("Pressione Enter para continuar!");
                            scan.nextLine();
                            break;
                        case 2:
                            listarAcervo();
                            System.out.println("Pressione Enter para continuar!");
                            scan.nextLine();
                            break;
                        case 3:
                            pesquisarLivro();
                            System.out.println("Pressione Enter para continuar!");
                            scan.nextLine();
                            break;
                        case 0:
                            System.out.println("Volte sempre!");
                            break;
                        default:
                            System.out.println("Opção inválida!");
                            break;
                    }
                } while (opcao != 0);
    }

    private static void cadastrarLivro() {
        String titulo = Input.scanString("Digite o título: ", scan);
        String autor = Input.scanString("Digite o autor: ", scan);
        int publicacao = Input.scanInt("Digite o ano de publicação: ", scan);
        int numeroPaginas = Input.scanInt("Digite o número de páginas: ", scan);
        Livro novoLivro = new Livro(titulo, autor, publicacao, numeroPaginas);
        try { //Já que a função 'adicionar'(Biblioteca.java) pode dar erro, usamos o 'try'.
            biblioteca.adicionar(novoLivro);
            System.out.println("Livro adicionado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }    
    
    }
    private static void listarAcervo() {
        var acervo = biblioteca.pesquisar(); //O tipo dessa var é a mesma da 'biblioteca.pesquisar()'', que é uma lista.
        //List<Livro> acervo = biblioteca.pesquisar(); --> Também é válido!!!
        imprimirLista(acervo);
    }

    private static void pesquisarLivro() {
        String titulo = Input.scanString("Digite o título que procura: ", scan);
        String pesquisaautor = Input.scanString("Deseja pesquisar por autor? (S/N): ", scan);
        List<Livro> livros; 
        if (pesquisaautor.toLowerCase().charAt(0) == 's') {
            String autor = Input.scanString("Digite o autor que procura: ", scan);
            livros = biblioteca.pesquisar(titulo, autor);
        } else {
            livros = biblioteca.pesquisar(titulo);
        }
        imprimirLista(livros);
    }

    private static void imprimirLista(List<Livro> acervo) {
        if (acervo == null || acervo.isEmpty()) {
            System.out.println("Nenhum livro encontrado!");
        } else{
         System.out.println("- Livros encontrados:");
        for (int i = 0; i < acervo.size(); i++) {
            System.out.println("Livro " + (i + 1) + ": " + acervo.get(i));
        }
    }
    }


}
