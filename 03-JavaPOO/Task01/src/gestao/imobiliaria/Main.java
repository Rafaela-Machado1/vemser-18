package gestao.imobiliaria;

import folha.pagamento.Carro;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        Imovel[] portfolio = new Imovel[2];

        for (int i = 0; i < portfolio.length; i++) {
            System.out.println("--- Qual Imóvel deseja cadastrar? ---");
            System.out.println("--- Digite 1 para apartamento");
            System.out.println("--- Digite 2 para casa");
            int tipoImovel = ler.nextInt();
            ler.nextLine();

            System.out.println("--- Digite os dados do " + (i + 1) + " imóvel ---");

            System.out.println("Endereço: ");
            String endereco = ler.nextLine();

            System.out.println("Area Total: ");
            double areaTotal = ler.nextDouble();

            System.out.println("Valor Base Aluguel: ");
            double valorBaseAluguel = ler.nextDouble();

            if (tipoImovel == 1) {
                System.out.println("Numero do Andar: ");
                int numeroAndar = ler.nextInt();

                System.out.println("Valor Condominio: ");
                double valorCondominio = ler.nextDouble();
                ler.nextLine();

                portfolio[i] = new Apartamento(endereco, areaTotal, valorBaseAluguel, numeroAndar, valorCondominio);
            } else {
                System.out.println("Tamanho do Quintal: ");
                double tamanhoQuintal = ler.nextDouble();

                System.out.println("Possui Piscina: ");
                boolean possuiPiscina = ler.nextBoolean();
                ler.nextLine();

                portfolio[i] = new Casa(endereco, areaTotal, valorBaseAluguel, tamanhoQuintal, possuiPiscina);
            }
        }

        System.out.println("--- Relatório da Imobiliária ---");

        for (int i = 0; i < portfolio.length; i++) {
            portfolio[i].exibirInformacoes();
            System.out.println("---------------------------");
        }
    }
}
