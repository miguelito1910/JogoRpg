package entities;

import entities.itens.Item;
import service.CatalogoItens;
import service.Console;

import java.util.ArrayList;
import java.util.List;

public class Loja {

    public void abrir(Personagem jogador) {
        int opcao;
        do {
            Console.titulo("Loja");
            System.out.println("Ouro: " + jogador.getOuro());
            System.out.println("1 - Comprar");
            System.out.println("2 - Vender");
            System.out.println("0 - Sair");

            opcao = Console.lerOpcao(0, 2);
            if (opcao == 1) {
                comprar(jogador);
            } else if (opcao == 2) {
                vender(jogador);
            }
        } while (opcao != 0);
    }

    private void comprar(Personagem jogador) {
        // A loja só mostra itens da classe do jogador (mais as poções, que servem para todos)
        List<Item> estoque = CatalogoItens.estoqueLoja(jogador.getClasse());
        int opcao;

        do {
            Console.titulo("Comprar");
            System.out.println("Ouro: " + jogador.getOuro() + " | Mochila: " + jogador.getInventario().espacoUsado()
                    + "/" + Inventario.CAPACIDADE);
            for (int i = 0; i < estoque.size(); i++) {
                System.out.println((i + 1) + " - " + estoque.get(i) + " - " + estoque.get(i).getPreco() + " ouro");
            }
            System.out.println("0 - Voltar");

            opcao = Console.lerOpcao(0, estoque.size());
            if (opcao == 0) {
                continue;
            }

            Item escolhido = estoque.get(opcao - 1);
            if (jogador.getInventario().espacoUsado() >= Inventario.CAPACIDADE) {
                System.out.println("Sua mochila está cheia!");
            } else if (!jogador.gastarOuro(escolhido.getPreco())) {
                System.out.println("Ouro insuficiente!");
            } else {
                jogador.getInventario().adicionar(escolhido);
                System.out.println("Você comprou " + escolhido.getNome() + "!");
            }
        } while (opcao != 0);
    }

    private void vender(Personagem jogador) {
        int opcao;
        do {
            Console.titulo("Vender");
            List<Item> vendaveis = new ArrayList<>();
            for (Item item : jogador.getInventario().getItens()) {
                if (item.isVendavel()) {
                    vendaveis.add(item);
                }
            }

            if (vendaveis.isEmpty()) {
                System.out.println("Você não tem nada para vender.");
                Console.aguardarEnter();
                return;
            }

            System.out.println("Ouro: " + jogador.getOuro());
            for (int i = 0; i < vendaveis.size(); i++) {
                System.out.println((i + 1) + " - " + vendaveis.get(i) + " - vale " + vendaveis.get(i).getPrecoVenda() + " ouro");
            }
            System.out.println("0 - Voltar");

            opcao = Console.lerOpcao(0, vendaveis.size());
            if (opcao != 0) {
                Item vendido = vendaveis.get(opcao - 1);
                jogador.getInventario().remover(vendido);
                jogador.adicionarOuro(vendido.getPrecoVenda());
                System.out.println("Você vendeu " + vendido.getNome() + " por " + vendido.getPrecoVenda() + " ouro.");
            }
        } while (opcao != 0);
    }
}
