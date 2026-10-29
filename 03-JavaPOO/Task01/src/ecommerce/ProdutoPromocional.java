package ecommerce;

public class ProdutoPromocional extends Produto {
    private double descontoPercentual;

    public ProdutoPromocional(String nome, double precoBase) {
        super(nome, precoBase);
        this.descontoPercentual = descontoPercentual;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() - (getPrecoBase() * (10.0 / 100));
    }
}
