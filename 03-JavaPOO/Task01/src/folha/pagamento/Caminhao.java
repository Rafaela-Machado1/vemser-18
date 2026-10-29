package folha.pagamento;

public class Caminhao extends Veiculo {
    private double capacidadeCargaToneladas;
    private int quantidadeEixos;

    public Caminhao(String marca, String modelo, int anoFabricacao, double precoBase, double capacidadeCargaToneladas, int quantidadeEixos) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.capacidadeCargaToneladas = capacidadeCargaToneladas;
        this.quantidadeEixos = quantidadeEixos;
    }

    @Override
    public double calcularImposto() {
        double imposto = 0;

        if (this.capacidadeCargaToneladas >= 50) {
            imposto += getPrecoBase() * 0.1;
        } else if (this.capacidadeCargaToneladas >= 30) {
            imposto += getPrecoBase() * 0.15;
        } else {
            imposto += getPrecoBase() * 0.2;
        }

        if (this.quantidadeEixos >= 5) {
            imposto += getPrecoBase() * 0.1;
        } else if (this.quantidadeEixos >= 3) {
            imposto += getPrecoBase() * 0.15;
        } else {
            imposto += getPrecoBase() * 0.2;
        }

        return imposto;
    }
}
