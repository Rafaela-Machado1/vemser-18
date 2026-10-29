package folha.pagamento;

import java.util.Scanner;

public class Main {
    public  static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Veiculo[] frota = new Veiculo[2];

        for (int i = 0; i < frota.length; i++){
            System.out.println("--- Qual Veículo deseja cadastrar? ---");
            System.out.println("--- Digite 1 para carro");
            System.out.println("--- Digite 2 para caminhão");
            int tipoVeiculo = ler.nextInt();
            ler.nextLine();

            System.out.println("--- Digite os dados do " + (i+1) + " veiculo ---");
            //String marca, String modelo, int anoFabricacao, double precoBase, double capacidadeCargaToneladas, int quantidadeEixos
            System.out.println("Marca: ");
            String marca = ler.nextLine();

            System.out.println("Modelo: ");
            String modelo = ler.nextLine();

            System.out.println("Ano de Fabricação: ");
            int anoFabricacao = ler.nextInt();

            System.out.println("Preço Base: ");
            double precoBase = ler.nextDouble();

            if (tipoVeiculo == 1){
                System.out.println("Quantidade de Portas: ");
                int quantidadeDePortas = ler.nextInt();

                System.out.println("Tem ar-condicionado: ");
                boolean temArCondicionado = ler.nextBoolean();

                ler.nextLine();

                frota[i] = new Carro(marca,modelo,anoFabricacao,precoBase,quantidadeDePortas,temArCondicionado);
            } else {
                System.out.println("Capacidade de Carga em Toneladas: ");
                double capacidadeCargaToneladas = ler.nextDouble();

                System.out.println("Quantidade de eixos: ");
                int quantidadeEixos = ler.nextInt();

                ler.nextLine();

                frota[i] = new Caminhao(marca,modelo,anoFabricacao,precoBase,capacidadeCargaToneladas,quantidadeEixos);
            }
        }

        System.out.println("--- Relatório da Frota ---");

        for (int i = 0; i < frota.length; i++){
            frota[i].exibirInformacoes();
            System.out.println("---------------------------");
        }
    }
}
