# AntiGravidade

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Avançado | `AdvancedRobot` | `ensino` | [`AntiGravidade.java`](./AntiGravidade.java) |

## Estratégia

Pensado para batalhas **melee** (todos contra todos). Cada inimigo e cada parede **empurra** o robô com uma força proporcional a `1 / distância²`, como ímãs de mesmo polo. Somando todas as forças, o robô descobre a melhor direção de fuga e se afasta de multidões e das bordas com um movimento fluido.

## Conceitos trabalhados

- **Classe interna estática** (`Inimigo`) para agrupar a posição de cada adversário.
- **Coleções:** `Map<String, Inimigo>` e `computeIfAbsent` (cria o registro na primeira vez que o inimigo é visto).
- **Vetores:** a força é somada separadamente nas componentes `x` e `y`.
- **Lei do inverso do quadrado:** quem está perto empurra muito mais do que quem está longe.
- **`onRobotDeath`:** remove do mapa os robôs destruídos.

## Como funciona

1. O radar gira sem parar para ver todos os inimigos; cada scan atualiza a posição no mapa.
2. `mover()` soma, para cada inimigo, `FORCA / dist²` na direção "do inimigo até mim".
3. Soma também a repulsão das quatro paredes.
4. O ângulo da força resultante é `atan2(forcaX, forcaY)`; o robô vai nessa direção, de frente ou de ré, o que for mais rápido.
5. A mira é simples: aponta para o último inimigo visto (o `Mestre` melhora isso).

## Como rodar

Nome `AntiGravidade`, pacote `ensino`. Monte uma batalha com 5 ou mais robôs de exemplo e observe como ele foge da confusão. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Adicione uma força de **atração** ao centro do campo para ele não ficar colado nas bordas.
2. Faça inimigos com mais energia empurrarem com mais força.
3. Mude o valor de `FORCA` e veja como o movimento muda.
