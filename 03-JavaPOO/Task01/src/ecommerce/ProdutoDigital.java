package ecommerce;

public class ProdutoDigital extends Produto {
    private double tamanhoArquivoMB;

    public ProdutoDigital(String nome, double precoBase, double tamanhoArquivoMB) {
        super(nome, precoBase);
        this.tamanhoArquivoMB = tamanhoArquivoMB;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() + (this.tamanhoArquivoMB * 0.1);
    }
}
