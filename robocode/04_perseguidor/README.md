# Perseguidor

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Intermediário | `AdvancedRobot` | `ensino` | [`Perseguidor.java`](./Perseguidor.java) |

## Estratégia

Procura o inimigo, **trava o radar** nele, aponta o canhão com precisão e se aproxima até ficar a cerca de 150 pixels. Se chegar perto demais, recua. Só atira quando o canhão já está quase alinhado.

## Conceitos trabalhados

- **`AdvancedRobot`:** comandos não bloqueantes (`setAhead`, `setTurnRight`, `setFire`...) que só acontecem quando `execute()` é chamado. Assim o robô anda, mira e gira o radar **no mesmo turno**.
- **Partes independentes:** `setAdjustGunForRobotTurn`, `setAdjustRadarForGunTurn` e `setAdjustRadarForRobotTurn`.
- **Radar lock:** girar o radar o dobro do necessário para ele "passar" do alvo e voltar, sem nunca perdê-lo.
- **Ângulo absoluto:** `getHeading() + e.getBearing()`.
- **`Utils.normalRelativeAngleDegrees`:** garante que o giro seja pelo caminho mais curto (−180° a 180°).

## Como funciona

| Parte | Cálculo |
|-------|---------|
| Radar | `normalRelativeAngleDegrees(absBearing - getRadarHeading()) * 2` |
| Canhão | `normalRelativeAngleDegrees(absBearing - getGunHeading())` |
| Corpo | `setTurnRight(e.getBearing())` + `setAhead(distância - 150)` |
| Tiro | Só se o erro de mira for menor que 10° e `getGunHeat() == 0` |

Se o radar parar de girar (perdeu o alvo), o laço de `run()` volta a varrer 360°.

## Como rodar

Nome `Perseguidor`, pacote `ensino`. Teste contra `sample.Tracker`, que tem estratégia parecida. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Transforme os 150 px numa constante e descubra qual valor vence mais contra `sample.Tracker`.
2. Tire o fator `* 2` do radar e observe o que acontece com a trava.
3. Comente as três linhas `setAdjust...` e explique a diferença no comportamento.
