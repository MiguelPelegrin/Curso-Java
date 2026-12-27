import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Modelos validarConta1 = new Modelos();

        validarConta1.modeloCadastro();

        Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
    }
}