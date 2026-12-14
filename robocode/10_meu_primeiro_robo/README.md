# MeuPrimeiroRobo

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 1 do [`robocode.md`](../robocode.md) | `Robot` | `alunos` | [`MeuPrimeiroRobo.java`](./MeuPrimeiroRobo.java) |

## Estratégia

Anda de um lado para o outro girando o canhão para varrer o campo e atira em quem o radar encontrar. Quando leva um tiro, vira de lado em relação ao atirador. Quando bate na parede, recua 50 pixels.

## Conceitos trabalhados

- **Herança:** a classe estende `Robot`.
- **Método `run()`:** é chamado no início de cada round; se terminar, o robô para. Por isso o `while (true)`.
- **Eventos:** `onScannedRobot`, `onHitByBullet` e `onHitWall`.
- **Comandos bloqueantes:** `ahead(100)` só termina depois que o tanque andou.

## Como funciona

| Método | O que faz |
|--------|-----------|
| `run()` | Frente 100 → canhão 360° → trás 100 → canhão 360°, em laço |
| `onScannedRobot(e)` | `fire(1)` |
| `onHitByBullet(e)` | `turnLeft(90 - e.getBearing())` |
| `onHitWall(e)` | `back(50)` |

## Para discutir em sala

O que acontece quando `onScannedRobot` dispara no meio do `ahead(100)`? O evento interrompe a ação em andamento, o robô atira e depois `run()` continua de onde parou.

## Como rodar

Nome `MeuPrimeiroRobo`, pacote `alunos`. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Faça o robô andar em **quadrado** (quatro vezes `ahead(200)` e `turnRight(90)`).
2. Mude a cor do corpo quando for atingido (`setBodyColor`).
3. Atire com potência proporcional à distância (`e.getDistance()`).
4. Imprima no console a energia do inimigo a cada scan (`out.println(e.getEnergy())`).
