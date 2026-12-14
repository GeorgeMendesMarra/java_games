# Torreta

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 3 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`Torreta.java`](./Torreta.java) |

## Estratégia

Fica **parada** e rastreia o inimigo com o radar travado, apontando o canhão exatamente para onde ele está. Funciona melhor em 1 contra 1: com vários inimigos o radar "pula" de um alvo para o outro.

## Conceitos trabalhados

- **Radar lock:** girar o radar o dobro do necessário para ele oscilar em cima do alvo.
- **`setAdjust...(true)`:** desacopla corpo, canhão e radar.
- **Ângulos relativos e absolutos, em radianos.**
- **`Utils.normalRelativeAngle`:** sempre o caminho mais curto.

## Como funciona

1. `run()` gira o radar infinitamente até achar alguém.
2. `onScannedRobot` calcula o ângulo absoluto: `getHeadingRadians() + e.getBearingRadians()`.
3. Radar: gira `2 × (ângulo absoluto − direção do radar)`.
4. Canhão: gira `ângulo absoluto − direção do canhão` (**mira direta**).
5. Atira com potência 2 se o canhão estiver frio e o erro for menor que 3°.

## Observação didática

A mira direta erra contra alvos em movimento, porque a bala demora alguns ticks para chegar. O robô [`14_atirador_linear`](../14_atirador_linear) resolve isso prevendo a posição futura.

## Como rodar

Nome `Torreta`, pacote `alunos`. Teste contra `sample.SittingDuck` (acerta tudo) e contra `sample.Walls` (erra bastante). Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Conte quantos scans por round o robô recebe (contador + `out.println` em `onRoundEnded`).
2. Faça a Torreta se mover alguns pixels quando levar um tiro, sem perder a trava do radar.
3. Calcule o percentual de acertos usando `onBulletHit` e `onBulletMissed`.
