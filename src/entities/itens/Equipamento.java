package entities.itens;

import entities.ClassePersonagem;
import entities.Personagem;

/**
 * Parte comum de Arma e Armadura: bônus, classe que pode usar e nível mínimo.
 */
public abstract class Equipamento extends Item {

    private final int bonus;
    private final ClassePersonagem classe;
    private final int nivelMinimo;

    protected Equipamento(String nome, int preco, int bonus, ClassePersonagem classe, int nivelMinimo) {
        super(nome, preco);
        this.bonus = bonus;
        this.classe = classe;
        this.nivelMinimo = nivelMinimo;
    }

    public int getBonus() { return bonus; }
    public ClassePersonagem getClasse() { return classe; }
    public int getNivelMinimo() { return nivelMinimo; }

    // "Ataque" ou "Defesa"
    protected abstract String getAtributo();

    // Coloca o equipamento no slot certo do personagem e devolve o que estava lá
    protected abstract Equipamento equiparEm(Personagem personagem);

    @Override
    public boolean podeSerUsadoPor(Personagem personagem) {
        return personagem.getClasse() == classe && personagem.getNivel() >= nivelMinimo;
    }

    @Override
    public String motivoBloqueio(Personagem personagem) {
        if (personagem.getClasse() != classe) {
            return "Esse item é exclusivo de " + classe.getNome() + ".";
        }
        return "Você precisa ser nível " + nivelMinimo + " para usar este item.";
    }

    @Override
    public String getResumo() {
        return "+" + bonus + " " + getAtributo() + " | " + classe.getNome() + " | nível " + nivelMinimo;
    }

    @Override
    public boolean usar(Personagem personagem) {
        Equipamento anterior = equiparEm(personagem);
        System.out.println(personagem.getNome() + " equipou " + getNome() + "! (+" + bonus + " " + getAtributo() + ")");
        if (anterior != null) {
            personagem.getInventario().adicionar(anterior);
            System.out.println(anterior.getNome() + " voltou para a mochila.");
        }
        return true;
    }
}
