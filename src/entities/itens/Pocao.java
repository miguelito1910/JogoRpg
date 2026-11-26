package entities.itens;

import entities.Personagem;

public class Pocao extends Item {

    private final int cura;

    public Pocao(String nome, int preco, int cura) {
        super(nome, preco);
        this.cura = cura;
    }

    public int getCura() { return cura; }

    @Override
    public String getTipo() { return "Poção"; }

    @Override
    public String getResumo() { return "+" + cura + " Vida"; }

    @Override
    public boolean usar(Personagem personagem) {
        if (personagem.getVida() >= personagem.getVidaMax()) {
            System.out.println("Sua vida já está cheia! A poção não foi gasta.");
            return false;
        }
        int curado = personagem.curar(cura);
        System.out.println(personagem.getNome() + " usou " + getNome() + " e recuperou " + curado + " de vida!");
        return true;
    }
}
