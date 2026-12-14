# ParedeSimples

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Iniciante | `Robot` | `ensino` | [`ParedeSimples.java`](./ParedeSimples.java) |

## Estratégia

Alinha o corpo com uma das quatro direções (norte, leste, sul ou oeste), vai até a parede e passa a **contornar o campo** rente às bordas, com o canhão virado para o centro. Quem anda pela borda só pode ser atacado por um lado. É uma versão simplificada do clássico `sample.Walls`.

## Conceitos trabalhados

- **Atributos (estado):** `tamanhoLado` e `andando` guardam informação entre métodos.
- **Tamanho do campo:** `getBattleFieldWidth()` e `getBattleFieldHeight()`.
- **Operador resto (`%`):** `getHeading() % 90` descobre quanto falta para alinhar o corpo.
- **Colisões:** `onHitRobot` para desviar de quem estiver no caminho.

## Como funciona

1. `turnLeft(getHeading() % 90)` alinha o corpo (ex.: 130° → vira 40° → fica em 90°).
2. `ahead(tamanhoLado)` leva o robô até a parede (a parede o faz parar).
3. O canhão gira 90° para apontar para dentro do campo e o corpo vira ao longo da parede.
4. No laço: percorre a parede até o canto e vira 90° à direita, para sempre.
5. Ao ver alguém, atira com potência 2; se estiver parado num canto, chama `scan()` para procurar outro alvo.

## Como rodar

Nome `ParedeSimples`, pacote `ensino`. Compare com `sample.Walls` numa mesma batalha. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Use `onHitByBullet` para inverter o sentido do contorno (girar à esquerda em vez de à direita).
2. Escolha a potência do tiro pela distância, como na `Sentinela`.
3. O que acontece se o canhão girar 90° para a **esquerda** no início? Explique.
