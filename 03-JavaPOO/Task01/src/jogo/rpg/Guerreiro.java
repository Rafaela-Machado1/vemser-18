package jogo.rpg;

public class Guerreiro extends Personagem {
    private int armadura;

    public Guerreiro(String nome, int vida, int nivel, int armadura) {
        super(nome, vida, nivel);
        this.armadura = armadura;
    }

    @Override
    public void receberDano(int dano) {
        if (dano - this.armadura < 0) {
            dano = 0;
            super.receberDano(dano);
        } else {
            super.receberDano(dano - this.armadura);
        }
    }
}
