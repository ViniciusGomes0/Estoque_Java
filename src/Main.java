import java.util.ArrayList;
import java.util.Scanner;

class Produto {
    int quantidade;
    String nome;
    int quantidade2;


    public Produto(String nome, int quantidade, int quantidade2) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.quantidade2 = quantidade2;

    }
}

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Login
        String usuarioCerto = "Gomes";
        String senhaCerta = "123";

        System.out.println("LOGIN: ");

        // Sistema de login com tentativa até acerto
        while (true) {
            System.out.print("Usuário: ");
            String usuario = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            if (usuario.equals(usuarioCerto) && senha.equals(senhaCerta)) {
                System.out.println("Login realizado com sucesso!\n");
                break;
            } else {
                System.out.println("Usuário ou senha incorretos! Tente novamente.\n");
            }
        }

        // Lista para armazenar os produtos
        ArrayList<Produto> listaProdutos = new ArrayList<>();

        // MENU PRINCIPAL
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("           MENU DO SISTEMA");
            System.out.println("=".repeat(40));
            System.out.println("1 - Adicionar produto");
            System.out.println("2 - Listar produtos cadastrados");
            System.out.println("3 - Sair");
            System.out.println("=".repeat(40));
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.println("\n" + "-".repeat(40));
                System.out.println("ADICIONAR PRODUTO");
                System.out.println("-".repeat(40));

                System.out.print("Digite o nome do produto: ");
                String nome = sc.nextLine();

                System.out.print("Digite a quantidade: ");
                int quantidade = sc.nextInt();
                sc.nextLine();

                System.out.print("Digite o código de barras: ");
                int quantidade2 = sc.nextInt();
                sc.nextLine();

                // Salvando na lista
                listaProdutos.add(new Produto(nome, quantidade, quantidade2));

                System.out.println("\nProduto cadastrado com sucesso!");

            } else if (opcao == 2) {
                System.out.println("\n" + "-".repeat(40));
                System.out.println("PRODUTOS CADASTRADOS");
                System.out.println("-".repeat(40));

                if (listaProdutos.isEmpty()) {
                    System.out.println("Nenhum produto cadastrado ainda.");
                } else {
                    for (int i = 0; i < listaProdutos.size(); i++) {
                        Produto p = listaProdutos.get(i);
                        System.out.println((i + 1) + " - " + p.nome + " | Quantidade: " + p.quantidade + "| Código: "+p.quantidade2);
                    }
                }

            } else if (opcao == 3) {
                System.out.println("\nFim...");
                break;

            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        sc.close();
    }
}
