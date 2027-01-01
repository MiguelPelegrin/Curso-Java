import java.util.Scanner;

public class Produtos {
    Scanner sc = new Scanner(System.in);
    private String nomeProduto;
    private String nome;
    private int quantProduto;
    private int quantTotalProduto;
    private int quantCod;
    private float valorProduto;

    public void nomeDoProduto(){
        System.out.println("Digite o nome do produto");
        setNomeProduto(sc.nextLine());
    }

    public void nomeAdmim(){
        System.out.println("Qual o nome do admim: ");
        setNome(sc.nextLine());
    }

    public void cadastrarProduto(){
        System.out.println("Qual a quant de produto que quer cadastrar: ");
        setQuantProduto(sc.nextInt());
        System.out.println("Qual o valor do produto: ");
        setValorProduto(sc.nextFloat());

        setQuantTotalProduto(getQuantProduto());
    }

    public void gerarCodProduto(){
        System.out.println("Deseja gerar cod para quantos produtos: ");
        setQuantCod(sc.nextInt());
    }


    public void status(){
        System.out.println("Nome admim: " + getNome());
        System.out.println("Nome produto: " + getNomeProduto());
        System.out.println("Quant de cod: " + getQuantCod());
        System.out.println("Quant de produtos: " + getQuantProduto());
        System.out.println("Quant total de produtos: " + getQuantTotalProduto());
        System.out.println("valor do produto: " + getValorProduto());
    }


    public int getQuantCod() {
        return quantCod;
    }

    private void setQuantCod(int quantCod) {
        this.quantCod = quantCod;
    }

    public int getQuantTotalProduto() {
        return quantTotalProduto;
    }

    private void setQuantTotalProduto(int quantTotalProduto) {
        this.quantTotalProduto = quantTotalProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    private void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getNome() {
        return nome;
    }

    private void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantProduto() {
        return quantProduto;
    }

    private void setQuantProduto(int quantProduto) {
        this.quantProduto = quantProduto;
    }

    public float getValorProduto() {
        return valorProduto;
    }

    private void setValorProduto(float valorProduto) {
        this.valorProduto = valorProduto;
    }
}
