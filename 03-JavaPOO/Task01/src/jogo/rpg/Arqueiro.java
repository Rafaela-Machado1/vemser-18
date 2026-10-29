package jogo.rpg;

import java.util.Random;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome, int vida, int nivel) {
        super(nome, vida, nivel);
    }

    Random sorteador = new Random();

    @Override
    public void ataque(Personagem alvo) {
        int danoAtaque = 15;
        int sorteio = sorteador.nextInt(10) + 1;
        if (sorteio >= 8) {
            danoAtaque = (15 + sorteio);
            alvo.receberDano(danoAtaque);
        } else {
            alvo.receberDano(danoAtaque);
        }
    }
}
