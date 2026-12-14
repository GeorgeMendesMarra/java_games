# PrimeiroRobo

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Iniciante | `Robot` | `ensino` | [`PrimeiroRobo.java`](./PrimeiroRobo.java) |

## Estratégia

Anda 100 pixels para frente, gira o canhão uma volta completa, anda 100 pixels para trás e gira o canhão de novo, repetindo para sempre. Como o radar está preso ao canhão, cada volta do canhão varre o campo inteiro. Quando o radar encontra alguém, o robô atira. Se levar um tiro, vira de lado em relação ao atirador.

## Conceitos trabalhados

- **Herança:** `PrimeiroRobo extends Robot` herda todos os comandos do tanque.
- **Sobrescrita (`@Override`):** `run()`, `onScannedRobot()` e `onHitByBullet()`.
- **Laço infinito:** `while (true)` mantém o robô agindo durante o round inteiro.
- **Comandos bloqueantes:** na classe `Robot`, cada comando termina antes do próximo começar.
- **Eventos:** métodos chamados pelo jogo quando algo acontece.

## Como funciona

| Método | Quando é chamado | O que faz |
|--------|------------------|-----------|
| `run()` | No início de cada round | Define as cores e entra no laço de movimento + varredura |
| `onScannedRobot(e)` | O radar viu um inimigo | Atira com potência 1 |
| `onHitByBullet(e)` | Levamos um tiro | Vira `90 - bearing` graus para ficar de lado em relação ao tiro |

## Como rodar

Crie o robô no editor do Robocode com o nome `PrimeiroRobo` e o pacote `ensino`, cole o código e compile. Teste contra `sample.SittingDuck` (parado) e depois contra `sample.Walls`. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Troque `ahead(100)` por um valor aleatório: `ahead(50 + Math.random() * 150)`.
2. Faça o robô andar em **quadrado** (quatro vezes `ahead(200)` e `turnRight(90)`).
3. Atire com potência maior quando o inimigo estiver perto (use `e.getDistance()`).
4. Mude a cor do corpo com `setBodyColor` sempre que levar um tiro.
