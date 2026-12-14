# MeuBot (Tank Royale)

| Origem | Classe base | Pacote | Arquivos |
|--------|-------------|--------|----------|
| Seção 14 do [`robocode.md`](../robocode.md) | `Bot` | (nenhum) | [`MeuBot.java`](./MeuBot.java), [`MeuBot.json`](./MeuBot.json) |

## O que é

O **Robocode Tank Royale** é a nova geração do Robocode. Este bot é o equivalente ao primeiro robô do Robocode clássico: anda para frente e para trás, varre o campo com o canhão e atira quando vê alguém.

## Diferenças em relação ao Robocode clássico

| | Robocode clássico | Tank Royale |
|---|---|---|
| Execução | Robôs rodam dentro do jogo | Cada bot é um **programa separado**, com `main()`, que se conecta ao servidor |
| Classe base | `Robot` / `AdvancedRobot` | `Bot` |
| Ângulos | 0° = norte, sentido horário | 0° = leste, sentido anti-horário |
| Dados do robô | `.properties` | `MeuBot.json` |
| Andar para frente | `ahead()` | `forward()` |
| Inimigo detectado | `onScannedRobot` | `onScannedBot` |
| Pacote da API | `robocode.*` | `dev.robocode.tankroyale.botapi.*` |

## Como funciona

| Parte | O que faz |
|-------|-----------|
| `main()` | Cria o bot e chama `start()`, que conecta ao servidor |
| Construtor | Lê nome, versão e autores de `MeuBot.json` |
| `run()` | Enquanto `isRunning()`: frente 100, canhão 360°, trás 100, canhão 360° |
| `onScannedBot(e)` | `fire(1)` |

## Como rodar

1. Baixe o Tank Royale no site oficial (<https://robocode-dev.github.io/tank-royale/>) e a biblioteca `robocode-tankroyale-bot-api` da mesma versão.
2. Na GUI do Tank Royale, inicie um servidor e uma batalha.
3. Compile e rode o bot, com `MeuBot.json` na mesma pasta:

```bash
javac -cp robocode-tankroyale-bot-api.jar MeuBot.java
java  -cp robocode-tankroyale-bot-api.jar:. MeuBot
```

No Windows, troque `:` por `;` no classpath. A API ainda evolui entre versões; confira a documentação da versão instalada.

## Desafios

1. Troque `"Nome do Aluno"` no JSON pelo seu nome e mude a descrição.
2. Reescreva a `Sentinela` (pasta `02_sentinela`) para o Tank Royale.
3. Como o Tank Royale aceita outras linguagens, escreva o mesmo bot em Python ou C# e compare.
