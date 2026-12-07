public class Main {
    public static void main(String[] args){

        Caneta c1 = new Caneta();
        c1.modelo = "BIC cristal";
        c1.cor = "Preta";
        //c1.ponta = 0.1;
        //c1.tampada = false;
        c1.tampar();
        c1.status();
        c1.carga = 60;
        c1.rabiscar();
    }
}