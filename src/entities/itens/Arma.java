package entities.itens;

import entities.ClassePersonagem;
import entities.Personagem;

public class Arma extends Equipamento {

    public Arma(String nome, int preco, int bonusAtaque, ClassePersonagem classe, int nivelMinimo) {
        super(nome, preco, bonusAtaque, classe, nivelMinimo);
    }

    @Override
    public String getTipo() { return "Arma"; }

    @Override
    protected String getAtributo() { return "Ataque"; }

    @Override
    protected Equipamento equiparEm(Personagem personagem) {
        return personagem.trocarArma(this);
    }
}
