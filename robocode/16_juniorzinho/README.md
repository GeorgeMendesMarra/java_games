# Juniorzinho

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 7 do [`robocode.md`](../robocode.md) | `JuniorRobot` | `alunos` | [`Juniorzinho.java`](./Juniorzinho.java) |

## Estratégia

Anda para frente e para trás varrendo com o canhão. Ao ver alguém, aponta o canhão para ele e atira: forte se estiver perto (menos de 200 px), fraco se estiver longe. Ao levar um tiro, anda virando para ficar de lado em relação ao atirador.

## Conceitos trabalhados

`JuniorRobot` é a API **mais simples** do Robocode, ótima para a primeira aula:

| `Robot` / `AdvancedRobot` | `JuniorRobot` |
|---------------------------|---------------|
| `onScannedRobot(ScannedRobotEvent e)` | `onScannedRobot()` sem parâmetros |
| `e.getDistance()` | campo `scannedDistance` |
| `e.getBearing()` (relativo) | campo `scannedAngle` (absoluto) |
| Cores com `java.awt.Color` | Cores são `int`: `black`, `white`, `red`, `orange`, `yellow`, `green`, `blue`, `purple`, `brown`, `gray` |
| Valores `double` | Valores `int` |

## Como funciona

| Método | O que faz |
|--------|-----------|
| `run()` | Define 5 cores (corpo, canhão, radar, bala, arco de scan) e repete frente/varredura/trás/varredura |
| `onScannedRobot()` | `turnGunTo(scannedAngle)` e atira com 3 ou 1 conforme `scannedDistance` |
| `onHitByBullet()` | `turnAheadLeft(100, 90 - hitByBulletBearing)` |
| `onHitWall()` | `back(50)` |

> **Correção em relação ao `robocode.md`:** lá o exemplo usa `setColors(Color.PINK, ...)`, que não compila, porque no `JuniorRobot` as cores são inteiros. Aqui o código usa as constantes da própria classe (`purple, black, blue, red, white`).

## Como rodar

Nome `Juniorzinho`, pacote `alunos`. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Use o campo `energy` para atirar mais fraco quando estiver com pouca energia.
2. Use `turnTo(scannedAngle)` e `ahead(...)` para perseguir o inimigo.
3. Reescreva o robô usando `Robot` e compare as duas versões.
