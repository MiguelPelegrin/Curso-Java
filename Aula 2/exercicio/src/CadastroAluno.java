import java.util.Scanner;

public class CadastroAluno {
    Scanner sc = new Scanner(System.in);

    String nome;
    int idade;
    String sala;
    float nota1;
    float nota2;
    float nota3;
    float media;

    void registro(){
        System.out.println("Qual seu nome: ");
        this.nome = sc.nextLine();

        System.out.println("Qual sua idade");
        idade = sc.nextInt();
        sc.nextLine();

        System.out.println("Qual sua sala. Ex: 2ºANO A");
        sala = sc.nextLine();
    }

    void notas(){
        System.out.println("Qual sua primeria nota: ");
        nota1 = sc.nextFloat();

        System.out.println("Qual sua segunda nota: ");
        nota2 = sc.nextFloat();

        System.out.println("Qual sua terceira nota: ");
        nota3 = sc.nextFloat();
    }

    void media(){
        media = (nota1 + nota2 + nota3) / 3 ;
    }

    void status(){
        System.out.println("Olá " + nome + " então você tem " + idade + " anos");
        System.out.println("Suas notas foram " + nota1 + ", " + nota2 + " e " + nota3);
        System.out.println("Sua média é " + media);
    }


}
