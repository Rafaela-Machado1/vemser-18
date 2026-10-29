package jogo.rpg;

public class Personagem {
    private String nome;
    private int vida;
    private int nivel;

    public Personagem(String nome, int vida, int nivel) {
        this.nome = nome;
        this.vida = vida;
        this.nivel = nivel;
    }

    public int getVida() {
        return vida;
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida - dano < 0) {
            vida = 0;
            System.out.println("Game-Over, sua vida está zerada.");
        }
    }

    public void ataque(Personagem alvo) {
        int danoAtaque = 10;
        alvo.receberDano(danoAtaque);
    }

    public void exibirInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida);
    }

}
