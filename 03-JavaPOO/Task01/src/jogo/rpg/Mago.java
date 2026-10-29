package jogo.rpg;

public class Mago extends Personagem{
    private int mana;

    public Mago(String nome, int vida, int nivel, int mana) {
        super(nome, vida, nivel);
        this.mana = mana;
    }

    @Override
    public void ataque(Personagem alvo) {
        int danoAtaque = 30;
        int custoManaAtaqueEspecial = 5;
        if (mana - custoManaAtaqueEspecial < 0){
            System.out.println("Ataque especial falhou, mana insuficiente");
        } else {
            alvo.receberDano(danoAtaque);
            mana -=5;
        }
    }
}
