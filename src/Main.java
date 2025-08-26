import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();

        LivrariaForm livrariaForm = new LivrariaForm();
        livrariaForm.setVisible(true);

        /*Scanner scan = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n* * * * * LIVRARIA * * * * *");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Editar Livro");
            System.out.println("3 - Listar Livros");
            System.out.println("4 - Listar Livros por Status");
            System.out.println("0 - Sair");
            System.out.println("* * * * * * * * * * * * * * *");
            System.out.println("Escolha uma opção: ");
            opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("* * * * Cadastro de Novo Livro * * * *");
                    System.out.println("Título do livro: ");
                    String titulo = scan.nextLine();
                    System.out.println("Nome do(s) autor(es): ");
                    String autores = scan.nextLine();
                    System.out.println("Nome do(s) tradutor(es): ");
                    String tradutores = scan.nextLine();
                    System.out.println("Edição do livro: ");
                    String edicao = scan.nextLine();
                    System.out.println("Editora do livro: ");
                    String editora = scan.nextLine();
                    System.out.println("Local de publicação: ");
                    String localPublicacao = scan.nextLine();
                    System.out.println("Data de publicação (yyyy-mm-dd): ");
                    String dataPublicacaoString = scan.nextLine();
                    Date dataPublicacao = Date.valueOf(dataPublicacaoString);
                    System.out.println("Número de páginas: ");
                    int numeroPaginas = scan.nextInt();
                    scan.nextLine();
                    System.out.println("Isbn: ");
                    String isbn = scan.nextLine();
                    Livro novoLivro = new Livro(titulo, autores, tradutores, edicao, editora, localPublicacao, dataPublicacao, numeroPaginas, isbn, 3);
                    dao.cadastrar(novoLivro);
                    break;

                case 2:
                    System.out.println("* * * * Edição de Livro * * * *");
                    System.out.println("ID do Livro a editar: ");
                    int idEditar = scan.nextInt();
                    scan.nextLine();
                    System.out.println("Novo título do Livro: ");
                    String novoTitulo = scan.nextLine();
                    System.out.println("Novo(s) autor(es): ");
                    String novoAutor = scan.nextLine();
                    System.out.println("Novo(s) tradutor(es): ");
                    String novoTradutor = scan.nextLine();
                    System.out.println("Nova edição do livro: ");
                    String novaEdicao = scan.nextLine();
                    System.out.println("Nova editora do livro: ");
                    String novaEditora = scan.nextLine();
                    System.out.println("Novo local de publicação: ");
                    String novoLocalPublicacao = scan.nextLine();
                    System.out.println("Nova data de publicação (yyyy-mm-dd): ");
                    String novaDataPublicacaoString = scan.nextLine();
                    Date novaDataPublicacao = Date.valueOf(novaDataPublicacaoString);
                    System.out.println("Novo número de páginas: ");
                    int novoNumeroPaginas = scan.nextInt();
                    scan.nextLine();
                    System.out.println("Novo isbn: ");
                    String novoIsbn = scan.nextLine();
                    System.out.println("Status (1-Baixa, 2-Manutenção ou 3-Ativo): ");
                    int novoStatus = scan.nextInt();
                    scan.nextLine();
                    Livro atualizado = new Livro(novoTitulo, novoAutor, novoTradutor, novaEdicao, novaEditora, novoLocalPublicacao, novaDataPublicacao, novoNumeroPaginas, novoIsbn, novoStatus);
                    atualizado.setId(idEditar);
                    dao.editar(atualizado);
                    break;

                case 3:
                    List<Livro> lista = dao.listarTodos();
                    System.out.println("* * * * Lista de Livros * * * *");
                    for (Livro l : lista) {
                        System.out.println(l.getId() + " | " + l.getTitulo() + " | " + l.getAutores() + " | " + l.getTradutores() + " | " + l.getEdicao() + " | " + l.getEditora() + " | " + l.getLocalPublicacao() + " | " + l.getDataPublicacao() + " | " + l.getNumeroPaginas() + " | " + l.getIsbn() + " | " + l.getStatus());
                    }
                    break;

                case 4:
                    System.out.println("* * * * Filtrar Livros por Status * * * *");
                    System.out.println("Digite o status (1-Baixa, 2-Manutenção ou 3-Ativo): ");
                    int statusFiltro = scan.nextInt();
                    scan.nextLine();
                    List<Livro> livrosFiltrados = dao.listarStatus(statusFiltro);
                    if (livrosFiltrados.isEmpty()) {
                        System.out.println("Nenhum livro encontrado com este status.");
                    } else {
                        System.out.println("\n* * * * Lista de Livros Filtrada * * * *");
                        for (Livro l : livrosFiltrados) {
                            System.out.println(l.getId() + " | " + l.getTitulo() + " | " + l.getAutores() + " | " + l.getTradutores() + " | " + l.getEdicao() + " | " + l.getEditora() + " | " + l.getLocalPublicacao() + " | " + l.getDataPublicacao() + " | " + l.getNumeroPaginas() + " | " + l.getIsbn() + " | " + l.getStatus());
                        }
                    }
                    break;

                case 0:
                    System.out.println("Saindo do sistema... byeeee!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }

        } while (opcao != 0);
        scan.close();*/
    }
}