# Dancarino

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Intermediário | `AdvancedRobot` | `ensino` | [`Dancarino.java`](./Dancarino.java) |

## Estratégia

Move-se **de lado** (perpendicular) em relação ao inimigo, como quem dança de um lado para o outro. O truque está na energia: atirar custa ao inimigo uma energia igual à potência do tiro (entre 0,1 e 3,0). Então, quando a energia dele cai nesse intervalo, o Dancarino entende que **acabou de sair uma bala** e inverte a direção. A bala foi mirada para onde ele estava indo e erra.

## Conceitos trabalhados

- **Strafing:** corpo a 90° (`PI / 2`) do inimigo, andando para frente ou para trás.
- **Detecção de tiro pela queda de energia:** compara a energia atual do inimigo com a do scan anterior.
- **Atributo que alterna entre 1 e −1:** `direcao = -direcao`.
- **Radianos:** uso dos métodos `...Radians()` e de `Utils.normalRelativeAngle`.

## Como funciona

1. Radar travado no inimigo.
2. `queda = energiaAnterior - e.getEnergy()`; se `0 < queda ≤ 3`, inverte `direcao`.
3. Vira o corpo para `bearing + 90°` e chama `setAhead(150 * direcao)`.
4. Mira direto no inimigo e atira com potência 2 se o canhão estiver frio e tiver mais de 5 de energia.
5. Bateu na parede? Inverte a direção.

> A queda de energia também acontece quando **nós** acertamos o inimigo. Por isso a detecção às vezes "erra"; o exercício 2 propõe uma correção.

## Como rodar

Nome `Dancarino`, pacote `ensino`. Teste contra `sample.Fire` e `sample.TrackFire`, que atiram bastante. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Acrescente aleatoriedade: inverta a direção também com 5% de chance a cada scan (`Math.random() < 0.05`).
2. Use `onBulletHit` para descontar da queda o dano que nós causamos (dica: `Rules.getBulletDamage`).
3. Varie a distância do `setAhead` em vez de usar sempre 150.
