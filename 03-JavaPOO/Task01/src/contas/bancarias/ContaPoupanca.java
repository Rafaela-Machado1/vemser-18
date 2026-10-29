package contas.bancarias;

public class ContaPoupanca extends ContaBancaria {
    public ContaPoupanca(String titular, int numeroConta, double saldo) {
        super(titular, numeroConta, saldo);
    }

    @Override
    public void sacar(double valorSaque) {
        if (getSaldo() - valorSaque < 0) {
            return;
        } else {
            super.sacar(valorSaque);
        }
    }

    public double renderRendimento(double taxa) {
        double rendimento = getSaldo() * taxa;
        depositar(rendimento);
        return getSaldo();
    }

    public void exibirInformacoes() {
        System.out.println("Titular: " + getTitular());
        System.out.println("Saldo: " + getSaldo());
    }

}

