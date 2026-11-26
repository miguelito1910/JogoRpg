
# ⚔️ Kill and Consume

Um RPG de fantasia em modo texto, desenvolvido em Java, no qual o jogador cria um personagem, explora diferentes regiões, enfrenta criaturas, coleta itens e se prepara para a batalha final contra o Dragão Gigante.

O jogo é executado pelo terminal e utiliza menus interativos para apresentar as opções de exploração, gerenciamento do personagem, inventário e loja.

## 🎮 Sobre o jogo

A aventura começa com a criação de um personagem. O jogador escolhe seu nome e uma entre três classes disponíveis: **Guerreiro**, **Mago** ou **Arqueiro**. Cada classe possui atributos e características próprias, que influenciam o combate e a evolução.

Durante a jornada, é possível explorar regiões com diferentes níveis de dificuldade, encontrar inimigos, obter ouro e itens, comprar equipamentos e evoluir de nível. O objetivo final é conseguir a Chave Negra, acessar o Covil do Dragão e derrotar o chefe final.

## ✨ Funcionalidades

- **Criação de personagem:** escolha de nome e classe entre Guerreiro, Mago e Arqueiro.
- **Sistema de atributos e evolução:** vida, ataque, defesa, experiência e progressão de nível.
- **Exploração:** cinco áreas disponíveis — Floresta, Caverna, Masmorra, Castelo e Covil do Dragão.
- **Eventos aleatórios:** encontros com inimigos, baús com ouro, descoberta de itens ou exploração sem acontecimentos.
- **Sistema de combate por turnos:** atacar, utilizar poções e tentar fugir de combates comuns.
- **Inimigos por região:** criaturas com atributos, recompensas e experiência próprios.
- **Chefe final:** Dragão Gigante com diferentes tipos de ataque e uma fase de fúria.
- **Inventário:** mochila com capacidade limitada, utilização de poções e gerenciamento de equipamentos.
- **Equipamentos:** armas e armaduras com bônus, requisitos de classe e nível.
- **Loja:** compra de poções e equipamentos, além da venda de itens.
- **Sistema de recompensas:** obtenção de ouro, experiência e itens após eventos e batalhas.
- **Item de missão:** a Chave Negra, obtida como drop raro do Fantasma do Rei, libera o Covil do Dragão.

## 🛡️ Classes de personagem

| Classe | Característica |
|---|---|
| **Guerreiro** | Mais resistente; recebe redução de dano dos ataques. |
| **Mago** | Possui o maior ataque base e chance de acerto crítico. |
| **Arqueiro** | Classe equilibrada, com maior chance de acerto crítico entre as três. |

Os atributos iniciais e os ganhos por nível variam conforme a classe escolhida.

## 🗺️ Regiões exploráveis

| Região | Descrição |
|---|---|
| **Floresta** | Primeira região da jornada, com inimigos e recompensas iniciais. |
| **Caverna** | Área com criaturas mais fortes e itens de nível superior. |
| **Masmorra** | Região de dificuldade maior, com novos inimigos e recompensas. |
| **Castelo** | Área avançada onde o jogador pode encontrar o Fantasma do Rei. |
| **Covil do Dragão** | Área final, liberada ao obter a Chave Negra. |

Nas explorações comuns, os eventos são sorteados aleatoriamente. O Covil do Dragão é reservado para o confronto final.

## 💻 Tecnologias utilizadas

- **Java** — linguagem de programação utilizada no desenvolvimento.
- **Programação Orientada a Objetos (POO)** — organização do código em classes, objetos, herança, encapsulamento e abstração.
- **Git e GitHub** — controle de versão e hospedagem do código-fonte.

## 📂 Estrutura do projeto

A estrutura principal do código-fonte está organizada da seguinte forma:

```text
JogoRpg/
├── src/
│   ├── application/
│   │   └── Main.java
│   ├── entities/
│   │   ├── Inimigos/
│   │   ├── itens/
│   │   ├── Cenario.java
│   │   ├── ClassePersonagem.java
│   │   ├── Exploracao.java
│   │   ├── Inventario.java
│   │   ├── Loja.java
│   │   ├── Personagem.java
│   │   └── SistemaCombate.java
│   └── service/
│       ├── CatalogoItens.java
│       ├── Console.java
│       └── SorteiaEvento.java
└── .gitignore
```

### Organização dos pacotes

- `application`: contém a classe principal que inicia o jogo.
- `entities`: reúne as entidades e regras centrais, como personagem, cenários, exploração, inventário, loja e combate.
- `entities.Inimigos`: contém a implementação dos inimigos e do chefe final.
- `entities.itens`: reúne a estrutura dos itens, poções, armas, armaduras e equipamentos.
- `service`: concentra serviços auxiliares, como catálogo de itens, leitura e saída pelo terminal e sorteios aleatórios.

## 🚀 Como executar

### Pré-requisitos

- **JDK 17 ou superior** instalado.
- Terminal ou PowerShell.
- Git (opcional, para clonar o repositório).

### 1. Clone o repositório

```bash
git clone https://github.com/miguelito1910/JogoRpg.git
cd JogoRpg
```

### 2. Compile o projeto

No PowerShell, na pasta raiz do projeto:

```powershell
$arquivos = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $arquivos
```

### 3. Execute o jogo

```powershell
java -cp out application.Main
```

O menu inicial será exibido no terminal. Siga as opções apresentadas para criar seu personagem e iniciar a aventura.

## 📌 Observações

- O jogo utiliza entrada e saída pelo terminal; mantenha o console aberto durante a execução.
- A mochila possui capacidade limitada. Itens de missão, como a Chave Negra, não ocupam espaço.
- A Chave Negra é um drop raro do Fantasma do Rei, encontrado no Castelo.
- O chefe final não permite fuga durante o combate.


