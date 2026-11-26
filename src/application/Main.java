package application;

import entities.ClassePersonagem;
import entities.Exploracao;
import entities.Loja;
import entities.Personagem;
import service.Console;

public class Main {

    public static void main(String[] args) {
        Console.titulo("Kill and Consume");
        Personagem jogador = criarPersonagem();

        Exploracao exploracao = new Exploracao();
        Loja loja = new Loja();

        int opcao;
        do {
            Console.titulo("Menu principal");
            System.out.println("1 - Explorar");
            System.out.println("2 - Ver personagem");
            System.out.println("3 - Inventário");
            System.out.println("4 - Loja");
            System.out.println("0 - Sair");

            opcao = Console.lerOpcao(0, 4);
            switch (opcao) {
                case 1:
                    exploracao.menuExploracao(jogador);
                    break;
                case 2:
                    jogador.mostrar();
                    Console.aguardarEnter();
                    break;
                case 3:
                    jogador.getInventario().abrirMenu(jogador);
                    break;
                case 4:
                    loja.abrir(jogador);
                    break;
                default:
                    break;
            }
        } while (opcao != 0 && !jogador.isBossDerrotado());

        if (jogador.isBossDerrotado()) {
            Console.titulo("Parabéns!");
            System.out.println(jogador.getNome() + " derrotou o Dragão Gigante e salvou o reino!");
            System.out.println("Fim de jogo. Obrigado por jogar!");
        } else {
            System.out.println("Até a próxima aventura!");
        }
    }

    private static Personagem criarPersonagem() {
        Console.titulo("Criação de personagem");
        String nome = Console.lerTexto("Digite o nome do seu personagem: ");
        if (nome.length() > 20) {
            nome = nome.substring(0, 20);
        }

        ClassePersonagem[] classes = ClassePersonagem.values();
        System.out.println("\nEscolha sua classe:");
        for (int i = 0; i < classes.length; i++) {
            ClassePersonagem c = classes[i];
            System.out.println((i + 1) + " - " + c.getNome() + " (Vida " + c.getVidaBase() + " | Ataque "
                    + c.getAtaqueBase() + " | Defesa " + c.getDefesaBase() + ")");
            System.out.println("    " + c.getDescricao());
        }

        ClassePersonagem escolhida = classes[Console.lerOpcao(1, classes.length) - 1];
        Personagem jogador = new Personagem(nome, escolhida);

        System.out.println("\nBem-vindo, " + escolhida.getNome() + " " + nome + "!");
        jogador.mostrar();
        Console.aguardarEnter();
        return jogador;
    }
}
