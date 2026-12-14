# Memorioso

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 10 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`Memorioso.java`](./Memorioso.java) |

## Objetivo

Mostrar como um robô **guarda informação**:

| Onde | Dura quanto | Exemplo no código |
|------|-------------|-------------------|
| Atributo de instância | Um round (o Robocode cria um objeto novo a cada round) | `acertosNoRound` |
| Atributo `static` | A batalha inteira | `acertosTotais` |
| Arquivo em `getDataFile` | Entre batalhas | `estatisticas.txt` |

## Conceitos trabalhados

- **`static` × instância.**
- **Gravação de arquivo:** o Robocode só permite gravar na pasta de dados do próprio robô, usando `getDataFile` e `RobocodeFileOutputStream` (cota de cerca de 200 KB).
- **`try-with-resources`:** fecha o arquivo automaticamente.
- **Tratamento de `IOException`.**

## Como funciona

| Evento | O que faz |
|--------|-----------|
| `onBulletHit` | Soma 1 nos dois contadores |
| `onRoundEnded` | Mostra no console os acertos do round e da batalha (para comparar os dois tipos de atributo) |
| `onBattleEnded` | Grava `Acertos totais: N` em `estatisticas.txt` |

O evento `onRoundEnded` foi acrescentado em relação ao `robocode.md` para deixar visível a diferença entre os dois contadores.

## Como rodar

Nome `Memorioso`, pacote `alunos`. Rode uma batalha com 5 rounds e acompanhe o console. O arquivo é criado na pasta de dados do robô, dentro de `robots/` (nas versões 1.9+ costuma ser `robots/.data/alunos/Memorioso.data/`). Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Leia o arquivo no início da batalha (`new FileReader(getDataFile(...))`) e mostre o resultado da batalha anterior.
2. Grave também o número de tiros e calcule o percentual de acerto.
3. Use as estatísticas para ajustar a potência do tiro nos rounds seguintes.
