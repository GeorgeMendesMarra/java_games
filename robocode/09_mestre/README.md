# Mestre

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Avançado | `AdvancedRobot` | `ensino` | [`Mestre.java`](./Mestre.java) |

## Estratégia

Junta as técnicas dos robôs anteriores:

| Parte | Técnica | Veio de |
|-------|---------|---------|
| Movimento | Anti-gravidade | `AntiGravidade` |
| Memória | Ficha de cada inimigo (posição, direção, velocidade, energia) | `AntiGravidade` (ampliada) |
| Escolha do alvo | Inimigo **mais próximo** | novo |
| Mira | Linear, no alvo escolhido | `Preditor` |

## Conceitos trabalhados

- **Separação de responsabilidades:** `run()` só chama `mover()`, `atirar()` e `execute()`; `onScannedRobot()` apenas **atualiza dados**.
- **Busca do menor valor numa coleção:** `escolherAlvo()` percorre o mapa e guarda o inimigo mais perto.
- **Retorno `null`** quando ainda não há nenhum inimigo conhecido.
- Reaproveitamento de código e de ideias entre classes.

## Como funciona

1. A cada turno o radar gira, o robô se move por anti-gravidade e tenta atirar.
2. `escolherAlvo()` recalcula a distância de cada inimigo (o Mestre se moveu desde o último scan) e devolve o mais próximo.
3. `atirar()` escolhe a potência pela distância (no máximo 1/4 da própria energia), simula o alvo turno a turno e mira no ponto previsto.
4. `onRobotDeath()` tira do mapa quem foi destruído.

## Como rodar

Nome `Mestre`, pacote `ensino`. Coloque-o numa batalha melee contra `AntiGravidade`, `Cacador` e robôs de exemplo. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Escolha o alvo pela **menor energia** em vez do mais próximo e compare os resultados.
2. Crie um critério misto (por exemplo, `distancia + energia * 5`).
3. Extraia a classe `Inimigo` para um arquivo próprio, com atributos privados e getters.
