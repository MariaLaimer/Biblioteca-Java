import java.util.Scanner;
import java.util.Comparator;
import java.util.List;

public class Main {
    // Dependências:
    private static Biblioteca biblioteca = new Biblioteca();
    private static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        String menu = """
                === Sistema Biblioteca ===
                Escolha uma das opções abaixo:
                1 - Adicionar Livro.
                2 - Remover Livro.
                3 - Listar Acervo.
                4 - Pesquisar Livro.
                5 - Editar Livro.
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
                    removerLivro();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 3:
                    listarAcervo();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 4:
                    pesquisarLivro();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 5:
                    editarLivro();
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
        var acervo = biblioteca.pesquisar();
        String titulo = Input.scanString("Digite o título: ", scan);
        String autor = Input.scanString("Digite o autor: ", scan);
        int publicacao = Input.scanInt("Digite o ano de publicação: ", scan);
        int numeroPaginas = Input.scanInt("Digite o número de páginas: ", scan);
        for (Livro livro : acervo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo) && livro.getAutor().equalsIgnoreCase(autor) &&
                    livro.getPublicacao() == publicacao) {
                System.out.println("Erro: Esse Livro já existe!");
                return; // Esse 'return' serve para sair do método, ou seja, não executar o resto.
            }
        }
        Livro novoLivro = new Livro(titulo, autor, publicacao, numeroPaginas);
        try { // Já que a função 'adicionar'(Biblioteca.java) pode dar erro, usamos o 'try'.
            biblioteca.adicionar(novoLivro);
            System.out.println("Livro adicionado com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void listarAcervo() {
        var acervo = biblioteca.pesquisar(); // O tipo dessa var é a mesma da 'biblioteca.pesquisar()'', uma lista.
        // List<Livro> acervo = biblioteca.pesquisar(); --> Também é válido!!!
        String menuListar = """
                Escolha uma das opções de listagem abaixo:
                1 - Listar Acervo.
                2 - Listar acervo por Ano de Publicação.
                """;
        System.out.println(menuListar);
        int opcaoListar = Input.scanInt("Digite sua escolha: ", scan);
        switch (opcaoListar) {
            case 1:
                imprimirLista(acervo);
                break;
            case 2:
                acervo.sort(Comparator.comparingInt(Livro::getPublicacao));
                imprimirLista(acervo);
                break;
            default:
                break;
        }
    }

    private static void removerLivro() {
        int indice = Input.scanInt("Digite o índice do Livro que deseja remover: ", scan);
        var acervo = biblioteca.pesquisar();
        for (int i = 0; i < acervo.size(); i++) {
            if ((i + 1) == indice) {
                Livro livroRemover = acervo.get(i);
                try {
                    biblioteca.remover(livroRemover);
                    System.out.println("Livro removido com sucesso!");
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        }
    }

    private static void pesquisarLivro() {
        String menuPesquisa = """
                Escolha uma das opções de pesquisa abaixo:
                1 - Pesquisar também por Autor.
                2 - Pesquisar também por Ano de Publicação.
                0 - Apenas pesquisar por Título.
                """;
        String titulo = Input.scanString("Digite o Título que procura: ", scan);
        System.out.println(menuPesquisa);
        int pesquisarOpcao = Input.scanInt("Digite sua escolha: ", scan);
        List<Livro> livros;
        switch (pesquisarOpcao) {
            case 1:
                String autor = Input.scanString("Digite o Autor do Livro que procura: ", scan);
                livros = biblioteca.pesquisar(titulo, autor);
                imprimirLista(livros);
                break;
            case 2:
                int ano1 = Input.scanInt("Digite o 1º ano do intervalo: ", scan);
                int ano2 = Input.scanInt("Digite o 2° ano do intervalo: ", scan);
                livros = biblioteca.pesquisar(titulo, ano1, ano2);
                imprimirLista(livros);
                break;
            case 0:
                livros = biblioteca.pesquisar(titulo);
                imprimirLista(livros);
                break;
            default:
                System.out.println("Opção inválida!");
                break;
        }
    }

    private static void editarLivro() {
        String menuEdicao = """
                Escolha uma das opções de edição abaixo:
                1 - Mudar Título.
                2 - Mudar Autor.
                3 - Mudar Ano de Publicação.
                4 - Mudar Número de Páginas.
                0 - Sair do Modo Edição.
                """;
        listarAcervo();
        int indice = Input.scanInt("Digite o índice do Livro que deseja editar: ", scan);
        var acervo = biblioteca.pesquisar();
        for (int i = 0; i < acervo.size(); i++) {
            if ((i + 1) == indice) {
                Livro livroEditar = acervo.get(i);
                try {
                    int opcaoEditar;
                    do {
                        System.out.println("Livro a ser editado: " + livroEditar);
                        System.out.print(menuEdicao);
                        opcaoEditar = Input.scanInt("Digite sua escolha: ", scan);
                        switch (opcaoEditar) {
                            case 1:
                                String novoTitulo = Input.scanString("Digite o novo Título: ", scan);
                                livroEditar.setTitulo(novoTitulo);
                                System.out.println("Pressione Enter para continuar!");
                                scan.nextLine();
                                break;
                            case 2:
                                String novoAutor = Input.scanString("Digite o novo Autor: ", scan);
                                livroEditar.setAutor(novoAutor);
                                System.out.println("Pressione Enter para continuar!");
                                scan.nextLine();
                                break;
                            case 3:
                                int novaPublicacao = Input.scanInt("Digite o novo Ano de Publicação: ", scan);
                                livroEditar.setPublicacao(novaPublicacao);
                                System.out.println("Pressione Enter para continuar!");
                                scan.nextLine();
                                break;
                            case 4:
                                int novoPaginas = Input.scanInt("Digite o novo Número de Páginas: ", scan);
                                livroEditar.setNumeroPaginas(novoPaginas);
                                System.out.println("Pressione Enter para continuar!");
                                scan.nextLine();
                                break;
                            case 0:
                                System.out.println("Saindo do Modo de Edição!");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                                break;
                        }
                    } while (opcaoEditar != 0 && !acervo.isEmpty());
                } catch (Exception e) {
                    System.out.println("Erro: Livro não encontrado!");
                }
            }
        }
    }

    private static void imprimirLista(List<Livro> acervo) {
        if (acervo == null || acervo.isEmpty()) {
            System.out.println("Nenhum livro encontrado!");
        } else {
            System.out.println("- Quantidade de livros: " + acervo.size());
            System.out.println("- Livros encontrados:");
            for (int i = 0; i < acervo.size(); i++) {
                System.out.println("Livro " + (i + 1) + ": " + acervo.get(i));
            }
        }
    }

}
