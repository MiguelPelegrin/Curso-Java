import java.math.BigDecimal;

public class Funcoens {
    private BigDecimal saldo = new BigDecimal("0");
    private boolean taxa = false;


    public void depositar() throws InterruptedException {
        while (true){
            System.out.println("Qual o valor do deposito: Ex: 100,00");
            BigDecimal valorDeposito = new BigDecimal(Modelos.sc.next().replace(",", "."));

            if(valorDeposito.compareTo(BigDecimal.ZERO) <= 0){
                System.out.println("Valor incompatível, tente novamente");
                continue;
            }

            saldo = saldo.add(valorDeposito);
            System.out.println("Valor depositado com sucesso !!!");

            System.out.println("[0]Deseja voltar ao menu?");
            System.out.println("[1]Realizar mais um deposito");
            int escolha = Modelos.sc.nextInt();

            if(escolha == 0){
                Thread.sleep(2000);
                Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
                break;
            }
        }
    }

    public void sacar() throws InterruptedException {
        while (true){
            System.out.println("Qual o valor que deseja sacar: ");
            BigDecimal valorSaque = new BigDecimal(Modelos.sc.next().replace(",", "."));

            if(valorSaque.compareTo(BigDecimal.ZERO) > 0 && saldo.compareTo(valorSaque) >= 0){
                System.out.println("Saque de " + valorSaque + " concluido !!!");
                saldo = saldo.subtract(valorSaque);

                System.out.println("[0]Deseja voltar ao menu?");
                System.out.println("[1]Realizar mais um saque");
                int escolha = Modelos.sc.nextInt();

                if(escolha == 0){
                    Thread.sleep(2000);
                    Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
                    break;
                }
            } else{
                System.out.println("Você não possue saldo o sulficiente");
            }
        }

    }

    public void consultaSaldo() throws InterruptedException {
        System.out.println("Seu saldo é de " + getSaldo());
        Thread.sleep(2000);
        System.out.println("Volrando ao menu");
        Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
    }

    public void pagarTaxa() throws InterruptedException {
        System.out.println("Sua taxa é de R$15,00. Deseja pagar? (s/n)");
        String pagaTaxa = Modelos.sc.next();

        if(pagaTaxa.equalsIgnoreCase("s" ) && saldo.compareTo(new BigDecimal("15.00")) >= 0 && !taxa){
            System.out.println("Pagamento concluido");
            saldo = saldo.subtract(new BigDecimal("15.00"));
            taxa = true;
            System.out.println("Voltando ao menu");
            Thread.sleep(2000);
            Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
        } else{
            System.out.println("OK voltando ao menu");
            Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
        }
    }

    public void FecharConta() throws InterruptedException {
        System.out.println("Deseja mesmo fechar a conta? (s/n)");
        String escolha = Modelos.sc.next();

        if(escolha.equalsIgnoreCase("s") && saldo.compareTo(BigDecimal.ZERO) <= 0 && taxa){
            System.out.println("Conta fechada");
            System.exit(0);
        }
        else if(escolha.equalsIgnoreCase("n")){
            System.out.println("Ok voltando para o menu");
            Thread.sleep(2000);
            Modelos.modeloMenu("Depositar","Sacar","Consultar saldo","Pagar taxa","Fechar conta");
        } else{
            System.out.println("Você esta com taxa não paga ou saldo na conta");
        }


    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public boolean isTaxa() {
        return taxa;
    }

    public void setTaxa(boolean taxa) {
        this.taxa = taxa;
    }
}
