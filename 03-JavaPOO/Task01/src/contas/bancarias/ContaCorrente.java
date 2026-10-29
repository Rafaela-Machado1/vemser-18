package contas.bancarias;

public class ContaCorrente extends ContaBancaria {
    private double valorCheckEspecial;

    public ContaCorrente(String titular, int numeroConta, double saldo, double valorCheckEspecial) {
        super(titular, numeroConta, saldo);
        this.valorCheckEspecial = valorCheckEspecial;
    }

    @Override
    public void sacar(double valorSaque) {
        double totalCheckEspecial = 0 - this.valorCheckEspecial;
        if (getSaldo() - valorSaque < totalCheckEspecial) {
            System.out.println("Saque negado: Seu saque excede o limite do saque especial");
        } else {
            super.sacar(valorSaque);
        }
    }
}



