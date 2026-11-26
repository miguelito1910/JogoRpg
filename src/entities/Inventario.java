package entities;

import entities.itens.ChaveNegra;
import entities.itens.Item;
import entities.itens.Pocao;
import service.Console;

import java.util.ArrayList;
import java.util.List;

public class Inventario {

    public static final int CAPACIDADE = 15;

    private final List<Item> itens = new ArrayList<>();

    // Retorna false se a mochila estiver cheia (itens de missão sempre cabem)
    public boolean adicionar(Item item) {
        if (item.ocupaEspaco() && espacoUsado() >= CAPACIDADE) {
            return false;
        }
        itens.add(item);
        return true;
    }

    public void remover(Item item) {
        itens.remove(item);
    }

    public List<Item> getItens() {
        return itens;
    }

    public int espacoUsado() {
        int total = 0;
        for (Item item : itens) {
            if (item.ocupaEspaco()) {
                total++;
            }
        }
        return total;
    }

    public boolean possuiChaveNegra() {
        for (Item item : itens) {
            if (item instanceof ChaveNegra) {
                return true;
            }
        }
        return false;
    }

    public List<Pocao> getPocoes() {
        List<Pocao> pocoes = new ArrayList<>();
        for (Item item : itens) {
            if (item instanceof Pocao) {
                pocoes.add((Pocao) item);
            }
        }
        return pocoes;
    }

    // Usa o item da posição informada (equipa, cura etc.) e remove da mochila se foi consumido
    public void usarItem(int indice, Personagem personagem) {
        Item item = itens.get(indice);

        if (!item.podeSerUsadoPor(personagem)) {
            System.out.println(item.motivoBloqueio(personagem));
            return;
        }

        itens.remove(indice);
        boolean consumido = item.usar(personagem);
        if (!consumido) {
            itens.add(indice, item);
        }
    }

    // Menu do inventário fora de combate
    public void abrirMenu(Personagem personagem) {
        int opcao;
        do {
            Console.titulo("Inventário");
            System.out.println("Mochila: " + espacoUsado() + "/" + CAPACIDADE + " | Ouro: " + personagem.getOuro());
            System.out.println("Arma equipada: " + descricaoEquipada(personagem.getArma()));
            System.out.println("Armadura equipada: " + descricaoEquipada(personagem.getArmadura()));
            System.out.println();

            if (itens.isEmpty()) {
                System.out.println("A mochila está vazia.");
                Console.aguardarEnter();
                return;
            }

            for (int i = 0; i < itens.size(); i++) {
                System.out.println((i + 1) + " - " + itens.get(i));
            }
            System.out.println("0 - Voltar");
            System.out.println("\nEscolha um item para usar/equipar:");

            opcao = Console.lerOpcao(0, itens.size());
            if (opcao != 0) {
                usarItem(opcao - 1, personagem);
            }
        } while (opcao != 0);
    }

    // Escolha de poção durante o combate. Retorna null se o jogador desistir.
    public Pocao escolherPocao() {
        List<Pocao> pocoes = getPocoes();
        if (pocoes.isEmpty()) {
            System.out.println("Você não possui nenhuma poção!");
            return null;
        }

        System.out.println("\nSuas poções:");
        for (int i = 0; i < pocoes.size(); i++) {
            System.out.println((i + 1) + " - " + pocoes.get(i).getNome() + " (+" + pocoes.get(i).getCura() + " Vida)");
        }
        System.out.println("0 - Voltar");

        int opcao = Console.lerOpcao(0, pocoes.size());
        return opcao == 0 ? null : pocoes.get(opcao - 1);
    }

    private String descricaoEquipada(Item item) {
        return item == null ? "nenhuma" : item.getNome() + " (" + item.getResumo() + ")";
    }
}
