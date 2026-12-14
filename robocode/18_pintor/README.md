# Pintor

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 9 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`Pintor.java`](./Pintor.java) |

## Objetivo

É um robô de **depuração visual**: não atira, só mostra na tela onde ele "acha" que o inimigo está. A técnica serve para conferir cálculos de qualquer outro robô (posição prevista, área segura, ponto de fuga...).

O que aparece na arena:

- um círculo vermelho semitransparente em volta do inimigo;
- uma linha amarela do Pintor até o inimigo;
- a distância em pixels, em branco.

## Conceitos trabalhados

- **`onPaint(Graphics2D g)`:** o mesmo `Graphics2D` do Java Swing.
- **Coordenadas da arena:** origem no canto **inferior** esquerdo, com `y` crescendo para cima (diferente do Swing).
- **Cores com transparência:** `new Color(255, 0, 0, 100)` (o quarto número é o alfa).
- **`String.format("%.0f px", dist)`** para formatar números.

## Como rodar

1. Nome `Pintor`, pacote `alunos`.
2. Durante a batalha, clique no nome do robô na lateral da janela e depois no botão **Paint**.

Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Copie o `onPaint` para o [`AtiradorLinear`](../14_atirador_linear) e desenhe o ponto previsto da mira.
2. Desenhe a "antena" do wall smoothing do [`RoboCompleto`](../15_robo_completo).
3. Mostre a energia do inimigo acima dele.
