package main;
import java.util.Scanner;
import java.util.List;

import controller.UsuarioController;
import model.Usuario;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        UsuarioController usuarioController = new UsuarioController();

        do {
            System.out.println("\n===== SISTEMA DE GERENCIAMENTO DE BIBLIOTECA =====\n");

            System.out.println("1- Cadastrar novo usuário");
            System.out.println("2- Empréstimo de livros");
            System.out.println("3- Consultar data de devolução");
            System.out.println("4- Remover usuário");
            System.out.println("5- Alterar usuário");
            System.out.println("6- Sair do app");

            System.out.print("\nDigite a opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {

                case 1:
                    System.out.print("Digite o nome do novo usuário: ");
                    String novoUsuario = sc.nextLine();

                    Usuario usuario = new Usuario(
                        (int)(Math.random() * 1000),
                        novoUsuario,
                        novoUsuario + "@email.com",
                        String.valueOf(Math.random()),
                        "999999999"
                    );

                    usuarioController.cadastrar(usuario);

                    System.out.println("Usuário " + novoUsuario + " cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o nome do usuário: ");
                    String usuarioEmprestimo = sc.nextLine();

                    System.out.print("Digite o nome do livro: ");
                    String livro = sc.nextLine();

                    System.out.println("Livro \"" + livro + "\" emprestado para " + usuarioEmprestimo);
                    break;

                case 3:
                    System.out.print("Digite o nome do usuário: ");
                    String usuarioConsulta = sc.nextLine();

                    List<Usuario> encontrados = usuarioController.buscarPorNome(usuarioConsulta);

                    if (!encontrados.isEmpty()) {
                        System.out.println("Usuário encontrado: " + encontrados.get(0).getNome());
                        System.out.println("Data de devolução: 30/03/2026");
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }

                    break;

                case 4:
                    System.out.print("Digite o nome do usuário a remover: ");
                    String usuarioRemover = sc.nextLine();

                    List<Usuario> listaRemover = usuarioController.buscarPorNome(usuarioRemover);

                    if (!listaRemover.isEmpty()) {
                        usuarioController.remover(listaRemover.get(0).getId());
                        System.out.println("Usuário " + usuarioRemover + " removido com sucesso!");
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }

                    break;

                case 5:
                    System.out.print("Digite o nome do usuário atual: ");
                    String usuarioAntigo = sc.nextLine();

                    List<Usuario> listaAlterar = usuarioController.buscarPorNome(usuarioAntigo);

                    if (!listaAlterar.isEmpty()) {
                        Usuario u = listaAlterar.get(0);

                        System.out.print("Digite o novo nome: ");
                        String usuarioNovo = sc.nextLine();

                        u.setNome(usuarioNovo);
                        usuarioController.alterar(u);

                        System.out.println("Usuário alterado de " + usuarioAntigo + " para " + usuarioNovo);
                    } else {
                        System.out.println("Usuário não encontrado!");
                    }

                    break;

                case 6:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while(opcao != 6);

        sc.close();
    }
}