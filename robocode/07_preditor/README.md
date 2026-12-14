# Preditor

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Avançado | `AdvancedRobot` | `ensino` | [`Preditor.java`](./Preditor.java) |

## Estratégia

1. Calcula a posição exata `(x, y)` do inimigo a partir da distância e do ângulo.
2. Supõe que ele vai continuar na mesma direção e velocidade e **simula turno a turno** onde ele estará quando a bala chegar (**mira linear**).
3. Mira nesse ponto futuro, e não onde o inimigo está agora.
4. Enquanto isso, **orbita** o inimigo, inverte o sentido quando detecta um tiro e corrige a rota para não bater nas paredes (**wall smoothing**).

## Conceitos trabalhados

- **Trigonometria no Robocode:** como 0 rad aponta para o norte e o ângulo cresce no sentido horário, `x` usa **seno** e `y` usa **cosseno**, e o ângulo até um ponto é `atan2(dx, dy)`.
- **Simulação com `while`:** avança o tempo até a bala alcançar o ponto previsto.
- **Métodos auxiliares privados:** `suavizarParede()` e `irParaAngulo()`.
- **API Java:** `Point2D.distance` e `Rectangle2D.Double.contains`.

## Como funciona

| Etapa | Detalhe |
|-------|---------|
| Radar | Trava no inimigo (fator 2) |
| Movimento | Ângulo = inimigo ± 90°; inverte quando a energia do inimigo cai entre 0 e 3 |
| Wall smoothing | Testa um ponto 160 px à frente; se estiver fora da área segura, gira 0,05 rad em direção ao centro e testa de novo (até 40 vezes) |
| Andar | Se precisar girar mais de 90°, anda de ré em vez de dar meia-volta |
| Potência | 3 (perto), 2 (médio) ou 1 (longe), no máximo 1/4 da própria energia |
| Mira | Simula o inimigo até `turnos × velocidadeBala ≥ distância` e aponta para lá |

## Como rodar

Nome `Preditor`, pacote `ensino`. Compare o aproveitamento de tiros contra `sample.Walls` (anda em linha reta, presa fácil para a mira linear) e contra `sample.SpinBot` (anda em círculo). Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Troque a mira linear por **mira circular**: considere também quanto o inimigo gira por turno (variação de `e.getHeadingRadians()` entre dois scans).
2. Desenhe o ponto previsto com `onPaint` (veja o robô `18_pintor`).
3. Ajuste o tamanho da "antena" do wall smoothing (160 px) e observe o efeito.
