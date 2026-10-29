package contas.bancarias;

public class Main {
    public static void main(String[] args) {
        ContaBancaria contaC = new ContaCorrente("Lucas", 1234, 100, 100);
        ContaBancaria contaP = new ContaPoupanca("Jorge", 5678, 100);

        contaC.sacar(50);
        contaC.sacar(200);
        contaP.sacar(50);
        contaP.renderRendimento(0.1);

        contaC.exibirInformacoes();
        contaP.exibirInformacoes();
    }


}
