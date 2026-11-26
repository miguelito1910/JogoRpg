package entities;

import entities.Inimigos.InimigoBase;
import entities.itens.ChaveNegra;
import entities.itens.Item;
import entities.itens.Pocao;
import service.Console;
import service.SorteiaEvento;

public class SistemaCombate {

    public enum Resultado {
        VITORIA, DERROTA, FUGA
    }

    private static final int CHANCE_FUGA = 60;

    private final SorteiaEvento sorteio = new SorteiaEvento();

    public Resultado iniciar(Personagem jogador, InimigoBase inimigo) {
        Console.titulo(inimigo.isBoss() ? "BATALHA FINAL" : "Combate");
        System.out.println("Você encontrou: " + inimigo.getNome() + "!");
        Console.pausa(1000);

        while (jogador.estaVivo() && inimigo.estaVivo()) {
            mostrarStatus(jogador, inimigo);

            System.out.println("1 - Atacar");
            System.out.println("2 - Usar poção");
            if (!inimigo.isBoss()) {
                System.out.println("3 - Fugir");
            }

            int opcao = Console.lerOpcao(1, inimigo.isBoss() ? 2 : 3);
            boolean gastouTurno;

            switch (opcao) {
                case 1:
                    atacar(jogador, inimigo);
                    gastouTurno = true;
                    break;
                case 2:
                    gastouTurno = usarPocao(jogador);
                    break;
                default:
                    if (tentarFugir()) {
                        return Resultado.FUGA;
                    }
                    gastouTurno = true;
                    break;
            }

            // Só quem gastou o turno apanha (voltar do menu de poções não custa nada)
            if (gastouTurno && inimigo.estaVivo()) {
                Console.pausa(600);
                inimigo.atacar(jogador);
                Console.pausa(600);
            }
        }

        if (!jogador.estaVivo()) {
            derrota(jogador);
            return Resultado.DERROTA;
        }

        vitoria(jogador, inimigo);
        return Resultado.VITORIA;
    }

    private void mostrarStatus(Personagem jogador, InimigoBase inimigo) {
        System.out.println();
        System.out.println(jogador.getNome() + " (Nv " + jogador.getNivel() + ")  "
                + barra(jogador.getVida(), jogador.getVidaMax()) + " " + jogador.getVida() + "/" + jogador.getVidaMax());
        System.out.println(inimigo.getNome() + "  "
                + barra(inimigo.getVidaAtual(), inimigo.getVidaMax()) + " " + inimigo.getVidaAtual() + "/" + inimigo.getVidaMax());
        System.out.println();
    }

    private String barra(int atual, int max) {
        int tamanho = 20;
        int cheios = (int) Math.ceil((double) atual * tamanho / max);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < tamanho; i++) {
            sb.append(i < cheios ? '#' : '-');
        }
        return sb.append(']').toString();
    }

    private void atacar(Personagem jogador, InimigoBase inimigo) {
        Personagem.ResultadoAtaque resultado = jogador.atacar();
        inimigo.receberDano(resultado.dano());

        String texto = jogador.getNome() + " " + jogador.getClasse().getVerboAtaque()
                + " e causou " + resultado.dano() + " de dano!";
        System.out.println(resultado.critico() ? "CRÍTICO! " + texto : texto);
        Console.pausa(600);
    }

    // Retorna true se uma poção foi realmente usada (gasta o turno)
    private boolean usarPocao(Personagem jogador) {
        Pocao pocao = jogador.getInventario().escolherPocao();
        if (pocao == null) {
            return false;
        }
        jogador.getInventario().remover(pocao);
        if (pocao.usar(jogador)) {
            return true;
        }
        jogador.getInventario().adicionar(pocao); // vida cheia: a poção não é gasta
        return false;
    }

    private boolean tentarFugir() {
        if (sorteio.chance(CHANCE_FUGA)) {
            System.out.println("Você conseguiu fugir do combate!");
            return true;
        }
        System.out.println("Você tentou fugir, mas não conseguiu!");
        return false;
    }

    private void derrota(Personagem jogador) {
        System.out.println("\nVocê foi derrotado...");
        int perdido = jogador.reviver();
        System.out.println("Você acordou na vila com a vida restaurada, mas perdeu " + perdido + " de ouro no caminho.");
    }

    private void vitoria(Personagem jogador, InimigoBase inimigo) {
        Console.titulo("Inimigo derrotado!");

        int ouro = sorteio.entre(inimigo.getOuroMin(), inimigo.getOuroMax());
        jogador.adicionarOuro(ouro);
        System.out.println("Você recebeu " + ouro + " de ouro!");
        jogador.ganharXp(inimigo.getXp());

        Item drop = inimigo.sortearDrop();
        if (drop instanceof ChaveNegra && !jogador.getInventario().possuiChaveNegra()) {
            jogador.getInventario().adicionar(drop);
            System.out.println("\n*** O " + inimigo.getNome() + " deixou cair a CHAVE NEGRA! ***");
            System.out.println("*** O Covil do Dragão foi liberado no menu de exploração! ***");
        }

        if (inimigo.isBoss()) {
            jogador.setBossDerrotado(true);
        }
    }
}
