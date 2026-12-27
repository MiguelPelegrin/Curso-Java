import java.util.Scanner;

public class Modelos {
    static Scanner sc = new Scanner(System.in);
    static Funcoens funcao = new Funcoens();

    public void modeloCadastro() {
        System.out.println("Deseja abrir uma conta? (s/n)");
        String decisao = sc.nextLine();

        if (decisao.equalsIgnoreCase("s")) {
            System.out.println("Abrindo conta !!!");
        } else {
            System.out.println("Fechando programa !!!");
            System.exit(0);
        }

        System.out.println("Qual seu nome. Ex: Miguel");
        String nome = sc.nextLine();

        System.out.println("Qual sua idade. Ex: 18");
        int idade = Integer.parseInt(sc.nextLine());

        if (idade >= 18) {
            System.out.println("Conta criada !!!");
            System.out.println();
        } else {
            System.out.println("Você não tem idade para abrir uma conta !!!");
            System.exit(0);
        }
    }

    public static void modeloMenu(
            String opcao1,
            String opcao2,
            String opcao3,
            String opcao4,
            String opcao5) throws InterruptedException {

        while (true){

            System.out.println("[1] " + opcao1);
            System.out.println("[2] " + opcao2);
            System.out.println("[3] " + opcao3);
            System.out.println("[4] " + opcao4);
            System.out.println("[5] " + opcao5);
            System.out.println("Escolha uma opção. Ex: 1");

            int escolha = sc.nextInt();

            if (escolha == 1) {
                funcao.depositar();

            } else if (escolha == 2) {
                funcao.sacar();

            } else if (escolha == 3) {
                funcao.consultaSaldo();

            } else if (escolha == 4) {
                funcao.pagarTaxa();

            } else if (escolha == 5) {
                funcao.FecharConta();

            } else {
                System.out.println("Opção inválida!");
            }
        }
    }
}
