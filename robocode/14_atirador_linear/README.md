# AtiradorLinear

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 5 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`AtiradorLinear.java`](./AtiradorLinear.java) |

## Estratégia

Supõe que o inimigo vai continuar na **mesma direção e velocidade** e calcula o ponto onde a bala e o inimigo vão se encontrar. O robô fica parado: o foco aqui é aprender a **mira linear**.

## Conceitos trabalhados

- **Trigonometria no Robocode:** `x = sen(ângulo) × distância`, `y = cos(ângulo) × distância` e `atan2(dx, dy)` para o ângulo até um ponto (0 rad = norte, sentido horário).
- **Simulação por iteração:** um `while` que avança o tempo tick a tick.
- **Classe `Rules`:** `Rules.getBulletSpeed(potencia)` aplica a fórmula oficial `20 − 3 × potência`.
- **`Point2D.distance`** e método auxiliar `escolherPotencia`.

## Como funciona

1. Escolhe a potência pela distância (3, 2 ou 1; no máximo 0,5 com energia abaixo de 15).
2. Calcula a posição atual do inimigo.
3. Move um inimigo "virtual" tick a tick até `tempo × velocidadeBala ≥ distância até ele`, sem deixá-lo sair da arena.
4. Aponta o canhão para o ponto previsto e mantém o radar travado.
5. Atira se o canhão estiver frio e faltar menos de 5° para alinhar.

## Como rodar

Nome `AtiradorLinear`, pacote `alunos`. Compare com a [`Torreta`](../12_torreta) contra `sample.Walls`: a diferença no número de acertos mostra o valor da previsão. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Implemente **mira circular** (assuma que a velocidade angular do inimigo é constante).
2. Desenhe o ponto previsto com `onPaint` (veja o [`Pintor`](../18_pintor)).
3. Use `onBulletHit` e `onBulletMissed` para medir o percentual de acertos.
