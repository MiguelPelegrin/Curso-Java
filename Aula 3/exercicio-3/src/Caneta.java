public class Caneta {
    public String modelo;
    public String cor;
    private float ponta;
    protected int carga;
    private boolean tampa;

    public void status(){
        System.out.println("Seu modelo é " + this.modelo);
        System.out.println("Sua cor é " + this.cor);
        System.out.println("Ponta: " + this.ponta);
        System.out.println("Carga: " + this.carga);
        System.out.println("Tampa: " + this.tampa);
    }

    public void rabiscar(){
        if (this.tampa == true){
            System.out.println("ERRO! Caneta tampada");
        } else{
            System.out.println("Pode rabiscar !!");
        }
    }

    public void tampar(){
        this.tampa = true;
    }

    public void destampar(){
        this.tampa = false;
    }

}
