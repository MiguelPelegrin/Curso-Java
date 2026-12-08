//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Caneta c1 = new Caneta("BIC cristal", "Preta");
        //c1.setModelo("Bic");
        //c1.setPonta(0.5f);
        

        System.out.println("Tenho uma caneta " + c1.getModelo() + " de ponta " + c1.getPonta());

        //Metodo construtor
    }
}