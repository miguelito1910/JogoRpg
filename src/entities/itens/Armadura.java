package entities.itens;

import entities.ClassePersonagem;
import entities.Personagem;

public class Armadura extends Equipamento {

    public Armadura(String nome, int preco, int bonusDefesa, ClassePersonagem classe, int nivelMinimo) {
        super(nome, preco, bonusDefesa, classe, nivelMinimo);
    }

    @Override
    public String getTipo() { return "Armadura"; }

    @Override
    protected String getAtributo() { return "Defesa"; }

    @Override
    protected Equipamento equiparEm(Personagem personagem) {
        return personagem.trocarArmadura(this);
    }
}
