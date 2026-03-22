import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import br.unifor.grupo17.dao.AlunoDAO;
import br.unifor.grupo17.dao.EmprestimoDAO;
import br.unifor.grupo17.dao.LivroDAO;
import br.unifor.grupo17.model.Aluno;
import br.unifor.grupo17.model.Livro;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Aluno (CRUD)");
            System.out.println("2 - Livro (CRUD)");
            System.out.println("3 - Empréstimo (Registrar / Devolver)");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    menuAluno();
                    break;
                case 2:
                    menuLivro();
                    break;
                case 3:
                    menuEmprestimo();
                    break;
                case 4:
                    System.out.println("Encerrando aplicação...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 4);
    }

    private static void menuAluno() {
        AlunoDAO dao = new AlunoDAO();
        int opcao;

        do {
            System.out.println("\n--- Menu Aluno ---");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar por ID");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Deletar");
            System.out.println("6 - Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcao) {
                    case 1:
                        Aluno a = new Aluno();
                        System.out.print("Nome: ");
                        a.setNomeAluno(sc.nextLine());
                        System.out.print("Matrícula: ");
                        a.setMatricula(sc.nextLine());
                        System.out.print("Data de nascimento (AAAA-MM-DD): ");
                        a.setDataNascimento(LocalDate.parse(sc.nextLine()));
                        dao.inserir(a);
                        System.out.println("Aluno inserido.");
                        break;
                    case 2:
                        List<Aluno> alunos = dao.listarTodos();
                        System.out.println("\n--- Lista de Alunos ---");
                        System.out.printf("%-5s %-25s %-15s %-12s\n", "ID", "Nome", "Matrícula", "Nascimento");
                        for (Aluno aluno : alunos) {
                            System.out.printf("%-5d %-25s %-15s %-12s\n",
                                    aluno.getIdAluno(),
                                    aluno.getNomeAluno(),
                                    aluno.getMatricula(),
                                    aluno.getDataNascimento());
                        }
                        break;
                    case 3:
                        System.out.print("ID do aluno: ");
                        Aluno aluno = dao.buscarPorId(sc.nextInt());
                        if (aluno != null) {
                            System.out.println("\n--- Aluno:"+aluno.getIdAluno()+" ---");
                            System.out.printf("%-5s %-25s %-15s %-12s\n", "ID", "Nome", "Matrícula", "Nascimento");
                            System.out.printf("%-5d %-25s %-15s %-12s\n",
                                    aluno.getIdAluno(),
                                    aluno.getNomeAluno(),
                                    aluno.getMatricula(),
                                    aluno.getDataNascimento());
                        }
                        else System.out.println("Aluno não encontrado.");
                        break;
                    case 4:
                        Aluno atualizar = new Aluno();
                        System.out.print("ID do aluno: ");
                        atualizar.setIdAluno(sc.nextInt());
                        sc.nextLine();
                        System.out.print("Novo nome: ");
                        atualizar.setNomeAluno(sc.nextLine());
                        System.out.print("Nova matrícula: ");
                        atualizar.setMatricula(sc.nextLine());
                        System.out.print("Nova data de nascimento: ");
                        atualizar.setDataNascimento(LocalDate.parse(sc.nextLine()));
                        dao.atualizar(atualizar);
                        System.out.println("Aluno atualizado.");
                        break;
                    case 5:
                        System.out.print("ID do aluno: ");
                        dao.deletar(sc.nextInt());
                        System.out.println("Aluno deletado.");
                        break;
                    case 6:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 6);
    }

    private static void menuLivro() {
        LivroDAO dao = new LivroDAO();
        int opcao;

        do {
            System.out.println("\n--- Menu Livro ---");
            System.out.println("1 - Inserir");
            System.out.println("2 - Listar");
            System.out.println("3 - Buscar por ID");
            System.out.println("4 - Atualizar");
            System.out.println("5 - Deletar");
            System.out.println("6 - Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcao) {
                    case 1:
                        Livro l = new Livro();
                        System.out.print("Título: ");
                        l.setTitulo(sc.nextLine());
                        System.out.print("Autor: ");
                        l.setAutor(sc.nextLine());
                        System.out.print("Ano de publicação: ");
                        l.setAnoPublicacao(sc.nextInt());
                        System.out.print("Quantidade em estoque: ");
                        l.setQuantidadeEstoque(sc.nextInt());
                        dao.inserir(l);
                        System.out.println("Livro inserido.");
                        break;
                    case 2:
                        List<Livro> livros = dao.listarTodos();
                        System.out.println("\n--- Lista de Livros ---");
                        System.out.printf("%-5s %-30s %-20s %-6s %-8s\n", "ID", "Título", "Autor", "Ano", "Estoque");
                        for (Livro livro : livros) {
                            System.out.printf("%-5d %-30s %-20s %-6d %-8d\n",
                                    livro.getIdLivro(),
                                    livro.getTitulo(),
                                    livro.getAutor(),
                                    livro.getAnoPublicacao(),
                                    livro.getQuantidadeEstoque());
                        }
                        break;
                    case 3:
                        System.out.print("ID do livro: ");
                        Livro livro = dao.buscarPorId(sc.nextInt());
                        if (livro != null) {
                            System.out.println("\n--- Livro: "+ livro.getIdLivro() +"---");
                            System.out.printf("%-5s %-30s %-20s %-6s %-8s\n", "ID", "Título", "Autor", "Ano", "Estoque");
                            System.out.printf("%-5d %-30s %-20s %-6d %-8d\n",
                                    livro.getIdLivro(),
                                    livro.getTitulo(),
                                    livro.getAutor(),
                                    livro.getAnoPublicacao(),
                                    livro.getQuantidadeEstoque());

                        }
                        else System.out.println("Livro não encontrado.");
                        break;
                    case 4:
                        Livro atualizar = new Livro();
                        System.out.print("ID do livro: ");
                        atualizar.setIdLivro(sc.nextInt());
                        sc.nextLine();
                        System.out.print("Novo título: ");
                        atualizar.setTitulo(sc.nextLine());
                        System.out.print("Novo autor: ");
                        atualizar.setAutor(sc.nextLine());
                        System.out.print("Novo ano de publicação: ");
                        atualizar.setAnoPublicacao(sc.nextInt());
                        System.out.print("Nova quantidade em estoque: ");
                        atualizar.setQuantidadeEstoque(sc.nextInt());
                        dao.atualizar(atualizar);
                        System.out.println("Livro atualizado.");
                        break;
                    case 5:
                        System.out.print("ID do livro: ");
                        dao.deletar(sc.nextInt());
                        System.out.println("Livro deletado.");
                        break;
                    case 6:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 6);
    }

    private static void menuEmprestimo() {
        int opcao;

        do {
            System.out.println("\n--- Menu Empréstimo ---");
            System.out.println("1 - Registrar empréstimo");
            System.out.println("2 - Devolver livro");
            System.out.println("3 - Buscar por título do livro");
            System.out.println("4 - Buscar por matrícula do aluno");
            System.out.println("5 - Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("ID do aluno: ");
                        int idAluno = sc.nextInt();
                        System.out.print("ID do livro: ");
                        int idLivro = sc.nextInt();
                        EmprestimoDAO.registrarEmprestimo(idAluno, idLivro);
                        System.out.println("Empréstimo registrado.");
                        break;
                    case 2:
                        System.out.print("ID do empréstimo: ");
                        int idEmprestimo = sc.nextInt();
                        EmprestimoDAO.devolverLivro(idEmprestimo);
                        System.out.println("Livro devolvido.");
                        break;
                    case 3:
                        System.out.print("Parte do título do livro: ");
                        String titulo = sc.nextLine();
                        EmprestimoDAO.buscarPorTituloLivro(titulo);
                        break;
                    case 4:
                        System.out.print("Matrícula do aluno: ");
                        String matricula = sc.nextLine();
                        EmprestimoDAO.buscarPorMatriculaAluno(matricula);
                        break;
                    case 5:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (SQLException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 5);
    }
}
