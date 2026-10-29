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

    @Override
    public double renderRendimento(double taxa) {
        return super.renderRendimento(taxa);
    }
}

