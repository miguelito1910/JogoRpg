package entities;

import entities.Inimigos.GerarInimigos;
import entities.Inimigos.InimigoBase;
import entities.itens.Item;
import service.CatalogoItens;
import service.Console;
import service.SorteiaEvento;

public class Exploracao {

    private final SorteiaEvento sorteio = new SorteiaEvento();
    private final SistemaCombate combate = new SistemaCombate();

    public void menuExploracao(Personagem jogador) {
        Cenario[] cenarios = Cenario.values();
        int opcao;

        do {
            Console.titulo("Escolha a sua jornada");
            for (int i = 0; i < cenarios.length; i++) {
                boolean bloqueado = estaBloqueado(cenarios[i], jogador);
                System.out.println((i + 1) + " - " + cenarios[i].getNome() + (bloqueado ? " (BLOQUEADO - exige a Chave Negra)" : ""));
            }
            System.out.println("0 - Voltar ao menu principal");

            opcao = Console.lerOpcao(0, cenarios.length);
            if (opcao == 0) {
                continue;
            }

            Cenario escolhido = cenarios[opcao - 1];
            if (estaBloqueado(escolhido, jogador)) {
                System.out.println("\nAs portas estão seladas. Dizem que o Fantasma do Rei guarda a Chave Negra...");
                Console.aguardarEnter();
            } else if (escolhido == Cenario.COVIL_DO_DRAGAO) {
                enfrentarDragao(jogador);
            } else {
                explorar(escolhido, jogador);
            }
        } while (opcao != 0 && !jogador.isBossDerrotado());
    }

    private boolean estaBloqueado(Cenario cenario, Personagem jogador) {
        return cenario.exigeChaveNegra() && !jogador.getInventario().possuiChaveNegra();
    }

    // Uma exploração comum: todos os cenários usam o mesmo fluxo
    private void explorar(Cenario cenario, Personagem jogador) {
        System.out.println("\n" + cenario.getIntroducao());
        Console.pausa(2000);

        switch (sorteio.sorteioEvento(5)) {
            case 0:
            case 1:
                System.out.println("Você entrou em combate contra uma criatura assustadora!");
                Console.pausa(2000);
                InimigoBase inimigo = GerarInimigos.criarInimigoPorCenario(cenario);
                combate.iniciar(jogador, inimigo);
                break;
            case 2:
                eventoBau(cenario, jogador);
                break;
            case 3:
                eventoItem(cenario, jogador);
                break;
            default:
                System.out.println("Nada aconteceu...");
                Console.pausa(1500);
                break;
        }

        Console.aguardarEnter();
    }

    private void eventoBau(Cenario cenario, Personagem jogador) {
        System.out.println("Você encontrou um baú!");
        Console.pausa(1500);
        int ouro = sorteio.entre(20, 50) * cenario.getTier();
        jogador.adicionarOuro(ouro);
        System.out.println("Você ganhou " + ouro + " de ouro!");
    }

    private void eventoItem(Cenario cenario, Personagem jogador) {
        System.out.println("Você encontrou um item!");
        Console.pausa(1500);
        Item item = CatalogoItens.sortearItem(jogador.getClasse(), cenario.getTier());
        System.out.println(item);
        if (jogador.getInventario().adicionar(item)) {
            System.out.println("O item foi guardado na mochila.");
        } else {
            System.out.println("Sua mochila está cheia! Você deixou o item para trás.");
        }
    }

    private void enfrentarDragao(Personagem jogador) {
        System.out.println("\n" + Cenario.COVIL_DO_DRAGAO.getIntroducao());
        Console.pausa(2000);
        System.out.println("Um dragão gigante empunhando duas metralhadoras bloqueia a saída.");
        System.out.println("Não é possível fugir desta batalha. Tem certeza?");
        System.out.println("1 - Enfrentar o dragão");
        System.out.println("2 - Recuar");

        if (Console.lerOpcao(1, 2) == 2) {
            return;
        }

        combate.iniciar(jogador, GerarInimigos.criarInimigoPorCenario(Cenario.COVIL_DO_DRAGAO));
    }
}
