package venda.ingresso;

public class IngressoVIP extends Ingresso {
    private double valorCamarote;
    private boolean temOpenBar;

    public IngressoVIP(String nomeEvento, double precoBase, double valorCamarote, boolean temOpenBar) {
        super(nomeEvento, precoBase);
        this.valorCamarote = valorCamarote;
        this.temOpenBar = temOpenBar;
    }

    @Override
    public double calcularPrecoFinal() {
        if (this.temOpenBar == true) {
            return getPrecoBase() + this.valorCamarote + 200;
        } else {
            return getPrecoBase() + this.valorCamarote;
        }
    }
}
