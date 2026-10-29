package jogo.rpg;

public class Main {
    public static void main(String[] args) {
        Personagem guerreiro = new Guerreiro("Joao", 100, 1, 10);
        Personagem mago = new Mago("Lucas", 100, 1, 10);
        Personagem arqueiro = new Arqueiro("Roberto", 100, 1);

        System.out.println("Jogo");

        mago.ataque(guerreiro);
        arqueiro.ataque(mago);
        mago.ataque(arqueiro);
        mago.ataque(arqueiro);
        mago.exibirInformacoes();
        guerreiro.exibirInformacoes();
        arqueiro.exibirInformacoes();

    }
}
