# Sentinela

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Iniciante | `Robot` | `ensino` | [`Sentinela.java`](./Sentinela.java) |

## Estratégia

Não se move. Gira o canhão de 10 em 10 graus, o que faz o radar (preso ao canhão) varrer o campo sem parar. Ao ver um inimigo, escolhe a potência do tiro pela distância: de perto é mais fácil acertar, então vale gastar mais energia.

| Distância | Potência |
|-----------|----------|
| menos de 150 px | 3 |
| de 150 a 400 px | 2 |
| mais de 400 px | 1 |

## Conceitos trabalhados

- Decisão com `if / else if / else`.
- Uso dos dados do evento: `e.getDistance()`.
- Constantes `static final` (`PERTO`, `MEDIO`) no lugar de "números mágicos".
- Regra do tiro: mais potência = mais dano, porém bala mais lenta (`velocidade = 20 - 3 × potência`) e mais energia gasta.

## Como funciona

| Método | O que faz |
|--------|-----------|
| `run()` | Gira o canhão 10° por vez, para sempre |
| `onScannedRobot(e)` | Escolhe a potência pela distância e atira |
| `onHitRobot(e)` | Se alguém encostar, atira com potência máxima |

## Limitação

Ficar parado facilita a vida de robôs que preveem a posição (veja o `Preditor`). Os robôs dos próximos níveis resolvem isso com movimento.

## Como rodar

Nome `Sentinela`, pacote `ensino`. Bons adversários: `sample.SpinBot` e `sample.Tracker`. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Mude a cor do corpo quando a energia ficar abaixo de 30 (`setBodyColor`).
2. Teste outros valores para `PERTO` e `MEDIO` e veja qual combinação vence mais.
3. Faça a Sentinela dar alguns passos (`ahead(50)`) sempre que levar um tiro.
