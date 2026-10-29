package venda.ingresso;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        ArrayList<Ingresso> ingressos = new ArrayList<>();

        System.out.println("Digite:");
        System.out.println("| 1 | para preencher um novo ingresso");
        System.out.println("| 2 | para sair");
        int decisaoUsuario = ler.nextInt();
        ler.nextLine();

        System.out.println("Digite:");
        System.out.println("| 1 | para preencher um ingresso Vip");
        System.out.println("| 2 | para preencher um ingresso Meia-Entrada");
        int tipoIngresso = ler.nextInt();
        ler.nextLine();

        while (decisaoUsuario == 1) {

            System.out.println("Nome do evento: ");
            String nomeEvento = ler.nextLine();

            System.out.println("Preço Base: ");
            double precoBase = ler.nextDouble();

            if (tipoIngresso == 1) {
                System.out.println("Valor Camarote: ");
                double valorCamarote = ler.nextDouble();

                System.out.println("Tem Open Bar: ");
                boolean temOpenBar = ler.nextBoolean();
                ler.nextLine();

                ingressos.add(new IngressoVIP(nomeEvento, precoBase, valorCamarote, temOpenBar));
            } else {
                System.out.println("Documento Comprobatório: ");
                String documentoComprobatorio = ler.nextLine();
                ler.nextLine();

                System.out.println("Percentual Desconto: ");
                double percentualDesconto = ler.nextDouble();
                ler.nextLine();

                ingressos.add(new IngressoMeia(nomeEvento, precoBase, documentoComprobatorio, percentualDesconto));
            }

            if (decisaoUsuario == 2) {
                break;
            } else {
                System.out.println("Digite:");
                System.out.println("| 1 | para preencher um novo ingresso");
                System.out.println("| 2 | para sair");
                decisaoUsuario = ler.nextInt();
                ler.nextLine();

                if (decisaoUsuario == 1) {
                    System.out.println("Digite:");
                    System.out.println("| 1 | para preencher um ingresso Vip");
                    System.out.println("| 2 | para preencher um ingresso Meia-Entrada");
                    tipoIngresso = ler.nextInt();
                    ler.nextLine();
                }
            }
        }

        System.out.println("--- Lista Ingressos ---");
        for (Ingresso ingresso : ingressos) {
            ingresso.exibirInformacoes();
            System.out.println("-------------");
        }
    }
}
