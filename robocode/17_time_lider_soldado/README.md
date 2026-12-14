# Time Lider + Soldado

| Exemplo | Classe base | Pacote | Arquivos |
|---------|-------------|--------|----------|
| 8 do [`robocode.md`](../robocode.md) | `TeamRobot` | `alunos` | [`Lider.java`](./Lider.java), [`Soldado.java`](./Soldado.java), [`MeuTime.team`](./MeuTime.team) |

Estes dois robôs trabalham juntos, por isso ficam na mesma pasta.

## Estratégia

| Robô | Papel |
|------|-------|
| **Lider** | Varre o campo com o radar, calcula a posição `(x, y)` de cada inimigo, envia para todos os companheiros e também atira |
| **Soldado** | Anda para frente e para trás; quando recebe uma posição do Lider, aponta o canhão para lá e atira |

O arquivo `MeuTime.team` monta um time com **1 Lider e 2 Soldados**.

## Conceitos trabalhados

- **`TeamRobot`:** robôs que trocam mensagens durante a batalha.
- **`broadcastMessage`:** envia um objeto a todos os companheiros. O objeto precisa ser `Serializable` (`Point2D.Double` é).
- **`onMessageReceived`:** recebe a mensagem como `Object`; o Soldado usa `instanceof` e cast para descobrir o tipo.
- **`isTeammate`:** evita fogo amigo.
- **Tratamento de exceção:** `IOException` ao enviar a mensagem.

## Como rodar

1. Crie os dois robôs no pacote `alunos` e compile.
2. Copie `MeuTime.team` para a pasta `robots/alunos/` do Robocode.
3. Em **Battle → New**, o time aparece como `alunos.MeuTime`. Coloque-o contra outros robôs ou times.

Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Crie uma classe `InfoInimigo implements Serializable` com nome, posição, velocidade e direção, e envie-a em vez do `Point2D`.
2. Faça o Soldado usar mira linear com os dados recebidos.
3. Transforme o Soldado num **droid** (`implements Droid`): ele ganha 20 de energia extra, mas fica sem radar.
