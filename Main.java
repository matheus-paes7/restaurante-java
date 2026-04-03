import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        String userCorreto = "admin";
        String senhaCorreta = "123";

        // LOGIN
        while (true) {
            System.out.print("Usuario: ");
            String user = sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            if (user.equals(userCorreto) && senha.equals(senhaCorreta)) {
                System.out.println("Login OK");
                break;
            } else {
                System.out.println("Erro, tente de novo\n");
            }
        }

        Carrinho carrinho = new Carrinho();
        int op = 0;

        // MENU
        while (op != 5) {

            System.out.println("\n1-Adicionar");
            System.out.println("2-Listar");
            System.out.println("3-Editar");
            System.out.println("4-Remover");
            System.out.println("5-Sair");
            System.out.print("Opcao: ");

            op = Integer.parseInt(sc.nextLine());

            if (op == 1) {
                System.out.println("1-Cachorro");
                System.out.println("2-Sushi");
                System.out.println("3-Pizza");
                System.out.println("4-Baguncinha");

                int escolha = Integer.parseInt(sc.nextLine());

                if (escolha == 1) carrinho.adicionar(new Produto("Cachorro"));
                else if (escolha == 2) carrinho.adicionar(new Produto("Sushi"));
                else if (escolha == 3) carrinho.adicionar(new Produto("Pizza"));
                else if (escolha == 4) carrinho.adicionar(new Produto("Baguncinha"));
                else System.out.println("Opcao invalida");

            } else if (op == 2) {
                carrinho.listar();

            } else if (op == 3) {
                carrinho.listar();
                System.out.print("Indice: ");
                int i = Integer.parseInt(sc.nextLine());

                System.out.print("Novo nome: ");
                String nome = sc.nextLine();

                carrinho.editar(i, new Produto(nome));

            } else if (op == 4) {
                carrinho.listar();
                System.out.print("Indice: ");
                int i = Integer.parseInt(sc.nextLine());

                carrinho.remover(i);

            } else if (op == 5) {
                System.out.println("Fim");

            } else {
                System.out.println("Opcao invalida");
            }
        }
    }
}