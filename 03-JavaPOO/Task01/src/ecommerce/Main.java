package ecommerce;

public class Main {
    public static void main(String[] args) {
        Produto produtoFisico = new ProdutoFisico("livro", 30.50, 0.50, 2);
        Produto produtoDigital = new ProdutoDigital("e-book", 15, 10);
        Produto produtoPromocional = new ProdutoPromocional("caderno", 20);

        System.out.println("--- Dados do E-Commerce ---");
        produtoFisico.exibirInformacoes();
        produtoDigital.exibirInformacoes();
        produtoPromocional.exibirInformacoes();

        System.out.println("-----------------------------");
    }
}
