# Espiral

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 2 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`Espiral.java`](./Espiral.java) |

## Estratégia

Gira e anda **ao mesmo tempo**, descrevendo círculos pelo campo. Isso faz dele um alvo difícil para robôs com mira direta. Atira com potência máxima em quem passar na frente do radar.

## Conceitos trabalhados

- **`setXxx` × comando bloqueante:** `setTurnRight(10000)` só **agenda** o giro; quem faz tudo acontecer é o `ahead(10000)`, que é bloqueante e executa giro e movimento juntos, tick a tick.
- **`setMaxVelocity`:** limita a velocidade a 5 px/tick.
- **Física do giro:** o giro máximo do corpo por tick é `10 − 0,75 × |velocidade|`. Mais devagar = curva mais fechada.
- Cores definidas uma a uma: `setBodyColor`, `setGunColor`, `setRadarColor`.

## Como funciona

| Método | O que faz |
|--------|-----------|
| `run()` | Agenda giro infinito à direita, limita a velocidade e anda "para sempre" |
| `onScannedRobot(e)` | `fire(3)` |
| `onHitRobot(e)` | Se o outro robô está à frente, recua 100; senão, avança 100 |

## Como rodar

Nome `Espiral`, pacote `alunos`. Compare com `sample.SpinBot`, que usa a mesma ideia. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Teste `setMaxVelocity` com 2, 5 e 8 e meça o tamanho do círculo.
2. Faça o robô se mover em círculo enquanto o canhão fica **travado** no inimigo (dica: `setAdjustGunForRobotTurn(true)` + mira da `Torreta`).
3. Alterne o sentido do giro a cada 100 ticks (`getTime()`).
