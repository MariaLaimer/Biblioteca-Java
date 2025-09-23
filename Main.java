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
            System.out.print("\033[H\033[2J"); //Mesma coisa que 'os.system("cls")' em Python!
            System.out.print(menu);
            opcao = Input.scanInt("Digite sua escolha: ", scan);
            switch (opcao) {
                case 1:
                    System.out.print("\033[H\033[2J");
                    cadastrarLivro();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 2:
                    System.out.print("\033[H\033[2J");
                    removerLivro();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 3:
                    System.out.print("\033[H\033[2J");
                    listarAcervo();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 4:
                    System.out.print("\033[H\033[2J");
                    pesquisarLivro();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 5:
                    System.out.print("\033[H\033[2J");
                    editarLivro();
                    System.out.println("Pressione Enter para continuar!");
                    scan.nextLine();
                    break;
                case 0:
                    System.out.print("\033[H\033[2J");
                    System.out.println("Volte sempre!");
                    break;
                default:
                    System.out.print("\033[H\033[2J");
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);
    }

    @SuppressWarnings("resource") // Scanner ficava amarelo no 'case 2'.
    private static void cadastrarLivro() {
        String menuTipoLivro = """
                Escolha uma das opções abaixo:
                1 - Livro Físico.
                2 - Livro Digital.
                """;
        String titulo = Input.scanString("Digite o título: ", scan);
        String autor = Input.scanString("Digite o autor: ", scan);
        int publicacao = Input.scanInt("Digite o ano de publicação: ", scan);
        int numeroPaginas = Input.scanInt("Digite o número de páginas: ", scan);
        System.out.println(menuTipoLivro);
        int opcaoTipoLivro = Input.scanInt("Digite sua escolha: ", scan);
        switch (opcaoTipoLivro) {
            case 1:
                int exemplares = Input.scanInt("Digite o Número de Exemplares: ", scan);
                String dimensoes = Input.scanString("Digite as Dimensões do Livro: ", scan);
                LivroFisico novoLivroF = new LivroFisico(titulo, autor, publicacao, numeroPaginas, exemplares,
                        dimensoes);
                try { // Já que a função 'adicionar'(Biblioteca.java) pode dar erro, usamos o 'try'.
                    biblioteca.adicionar(novoLivroF);
                    System.out.println("Livro Físico adicionado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            case 2:
                String formato = Input.scanString("Digite o formato do Livro: ", scan);
                System.out.print("Digite o Tamanho do Arquivo: ");
                double tamanho = new java.util.Scanner(System.in).nextDouble();
                LivroDigital novoLivroD = new LivroDigital(titulo, autor, publicacao, numeroPaginas, formato, tamanho);
                try { // Já que a função 'adicionar'(Biblioteca.java) pode dar erro, usamos o 'try'.
                    biblioteca.adicionar(novoLivroD); //'Biblioteca' é a classe e 'biblioteca' é uma instância.
                    System.out.println("Livro Digital adicionado com sucesso!");
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
                break;
            default:
                System.out.println("Opção inválida!");
                break;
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
                System.out.print("\033[H\033[2J");
                imprimirLista(acervo);
                break;
            case 2:
                System.out.print("\033[H\033[2J");
                acervo.sort(Comparator.comparingInt(Livro::getPublicacao));
                imprimirLista(acervo);
                break;
            default:
                break;
        }
    }

    private static void removerLivro() { 
        var acervo = biblioteca.pesquisar();
        imprimirLista(acervo);
        int indice = Input.scanInt("Digite o índice do Livro que deseja remover: ", scan);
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

    @SuppressWarnings("resource")
    private static void editarLivro() {
        String menuEdicaoFis = """
                Escolha uma das opções de edição abaixo:
                1 - Mudar Título.
                2 - Mudar Autor.
                3 - Mudar Ano de Publicação.
                4 - Mudar Número de Páginas.
                5 - Mudar Número de Exemplares.
                6 - Mudar Dimensões.
                0 - Sair do Modo Edição.
                """;
        String menuEdicaoDig = """
                Escolha uma das opções de edição abaixo:
                1 - Mudar Título.
                2 - Mudar Autor.
                3 - Mudar Ano de Publicação.
                4 - Mudar Número de Páginas.
                5 - Mudar Formato do Arquivo.
                6 - Mudar Tamanho do Arquivo.
                0 - Sair do Modo Edição.
                """;
        var acervo = biblioteca.pesquisar();
        imprimirLista(acervo);
        int indice = Input.scanInt("Digite o índice do Livro que deseja editar: ", scan);
        for (int i = 0; i < acervo.size(); i++) {
            if ((i + 1) == indice) {
                Livro livroEditar = acervo.get(i);
                try {
                    int opcaoEditar;
                    do {
                        System.out.print("\033[H\033[2J");
                        System.out.println("Livro a ser editado: " + livroEditar);
                        if (livroEditar instanceof LivroFisico) {
                            System.out.println(menuEdicaoFis);
                        } else {
                            System.out.println(menuEdicaoDig);
                        }
                        opcaoEditar = Input.scanInt("Digite sua escolha: ", scan);
                        switch (opcaoEditar) {
                            case 1:
                                String novoTitulo = Input.scanString("Digite o novo Título: ", scan);
                                if (livroEditar instanceof LivroDigital) {
                                    if (livroDigitalExiste(novoTitulo, livroEditar.getAutor(),
                                            livroEditar.getPublicacao())) {
                                        return;
                                    }
                                }
                                if (livroEditar instanceof LivroFisico) {
                                    if (livroFisicoExiste(novoTitulo, livroEditar.getAutor(),
                                            livroEditar.getPublicacao())) {
                                        return;
                                    }
                                }
                                livroEditar.setTitulo(novoTitulo);
                                System.out.println("Pressione Enter para continuar!");
                                scan.nextLine();
                                break;
                            case 2:
                                String novoAutor = Input.scanString("Digite o novo Autor: ", scan);
                                if (livroEditar instanceof LivroDigital) {
                                    if (livroDigitalExiste(livroEditar.getTitulo(), novoAutor,
                                            livroEditar.getPublicacao())) {
                                        return;
                                    }
                                }
                                if (livroEditar instanceof LivroFisico) {
                                    if (livroFisicoExiste(livroEditar.getTitulo(), novoAutor,
                                            livroEditar.getPublicacao())) {
                                        return;
                                    }
                                }
                                livroEditar.setAutor(novoAutor);
                                System.out.println("Pressione Enter para continuar!");
                                scan.nextLine();
                                break;
                            case 3:
                                int novaPublicacao = Input.scanInt("Digite o novo Ano de Publicação: ", scan);
                                if (livroEditar instanceof LivroDigital) {
                                    if (livroDigitalExiste(livroEditar.getTitulo(), livroEditar.getAutor(),
                                            novaPublicacao)) {
                                        return;
                                    }
                                }
                                if (livroEditar instanceof LivroFisico) {
                                    if (livroFisicoExiste(livroEditar.getTitulo(), livroEditar.getAutor(),
                                            novaPublicacao)) {
                                        return;
                                    }
                                }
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
                            case 5:
                                if (livroEditar instanceof LivroFisico) {
                                    int novoExemplares = Input.scanInt("Digite o novo Número de Exemplares: ", scan);
                                    ((LivroFisico) livroEditar).setNumeroExemplares(novoExemplares);
                                    System.out.println("Pressione Enter para continuar!");
                                    scan.nextLine();
                                    break;
                                } else {
                                    String novoFormtArq = Input.scanString("Digite o novo Formato de Arquivo: ", scan);
                                    ((LivroDigital) livroEditar).setFormatoArquivo(novoFormtArq);
                                    System.out.println("Pressione Enter para continuar!");
                                    scan.nextLine();
                                    break;
                                }
                            case 6:
                                if (livroEditar instanceof LivroFisico) {
                                    String novoDimensoes = Input.scanString("Digite as novas Dimensões: ", scan);
                                    ((LivroFisico) livroEditar).setDimensoes(novoDimensoes);
                                    System.out.println("Pressione Enter para continuar!");
                                    scan.nextLine();
                                    break;
                                } else {
                                    System.out.print("Digite o novo Tamanho do Arquivo: ");
                                    double novoTamanho = new java.util.Scanner(System.in).nextDouble();
                                    ((LivroDigital) livroEditar).setTamanhoArquivo(novoTamanho);
                                    System.out.println("Pressione Enter para continuar!");
                                    scan.nextLine();
                                    break;
                                }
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

    public static boolean livroDigitalExiste(String titulo, String autor, int publicacao) {
        var acervo = biblioteca.pesquisar();
        for (Livro livro : acervo) {
            if (livro instanceof LivroDigital && livro.getTitulo().equalsIgnoreCase(titulo)
                    && livro.getAutor().equalsIgnoreCase(autor) &&
                    livro.getPublicacao() == publicacao) {
                System.out.println("Erro: Esse Livro Digital já existe!");
                return true; // Função Booleana que vai retornar se Livro já existe(True) ou não().
            }
        }
        return false;
    }

    public static boolean livroFisicoExiste(String titulo, String autor, int publicacao) {
        var acervo = biblioteca.pesquisar();
        for (Livro livro : acervo) {
            if (livro instanceof LivroFisico && livro.getTitulo().equalsIgnoreCase(titulo)
                    && livro.getAutor().equalsIgnoreCase(autor) &&
                    livro.getPublicacao() == publicacao) {
                System.out.println("Erro: Esse Livro Físico já existe!");
                return true;
            }
        }
        return false;
    }
}
