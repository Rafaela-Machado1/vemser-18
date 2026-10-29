package folha.pagamento;

public class Carro extends Veiculo{
    private int quantidadeDePortas;
    private boolean temArCondicionado;

    public Carro(String marca, String modelo, int anoFabricacao, double precoBase, int quantidadeDePortas, boolean temArCondicionado) {
        super(marca, modelo, anoFabricacao, precoBase);
        this.quantidadeDePortas = quantidadeDePortas;
        this.temArCondicionado = temArCondicionado;
    }

    @Override
    public double calcularImposto() {
        if (getPrecoBase() >300000.0 ){
            return getPrecoBase()*0.5;
        }
        else {
            return getPrecoBase()*0.3;
        }
    }

}
