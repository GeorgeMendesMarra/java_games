# Cacador

| Nível | Classe base | Pacote | Arquivo |
|-------|-------------|--------|---------|
| Intermediário | `AdvancedRobot` | `ensino` | [`Cacador.java`](./Cacador.java) |

## Estratégia

Funciona como uma **máquina de estados** com dois modos:

| Estado | Comportamento | Muda quando... |
|--------|---------------|----------------|
| `BUSCA` | Gira o radar e o corpo e anda um pouco | ...vê um inimigo → `ATAQUE` |
| `ATAQUE` | Persegue a ~200 px e atira | ...passa mais de 5 turnos sem ver ninguém → `BUSCA` |

A potência do tiro é proporcional à **própria energia** (`energia / 10`, entre 0,1 e 3), para o robô não morrer de tanto atirar quando está fraco.

## Conceitos trabalhados

- **`enum`** para representar os estados.
- **Contador de turnos** (`turnosSemVer`) para detectar que o alvo sumiu.
- **`Math.min` / `Math.max`** para limitar um valor a um intervalo.
- Divisão de tarefas: `run()` cuida da busca e `onScannedRobot()` cuida do ataque.

## Como funciona

1. A cada volta do laço, `turnosSemVer` aumenta. Passou de 5? Volta para `BUSCA`.
2. Em `BUSCA`, agenda giro de radar, giro de corpo e um passo à frente.
3. `onScannedRobot` coloca o robô em `ATAQUE`, zera o contador, trava o radar, persegue e mira.
4. Atira se o canhão estiver frio e o erro de mira for menor que 0,15 rad (≈ 8,6°).
5. Se colidir com alguém, atira com potência 3.

## Como rodar

Nome `Cacador`, pacote `ensino`. Bom para batalhas com vários robôs de exemplo ao mesmo tempo. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Acrescente um terceiro estado, **`FUGA`**, para quando a energia estiver abaixo de 20.
2. Use `switch` em vez de `if` para tratar os estados.
3. Mostre o estado atual no console (`out.println`) sempre que ele mudar.
