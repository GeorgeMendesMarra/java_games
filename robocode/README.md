# 🤖 Robocode: materiais e robôs

Esta pasta tem os materiais de estudo e, ao lado deles, cada robô dos materiais [`robocode.md`](./robocode.md) e [`robocode_robos_exemplo.md`](./robocode_robos_exemplo.md) na **sua própria pasta**, com o código-fonte comentado e um `README.md` explicando a estratégia, os conceitos de Java envolvidos e desafios para os alunos.

As pastas são numeradas na ordem sugerida de estudo dentro de cada trilha.

## Trilha 1 — Robôs de exemplo por nível (pacote `ensino`)

Origem: [`robocode_robos_exemplo.md`](./robocode_robos_exemplo.md)

| Pasta | Robô | Nível | Classe base | Ideia principal |
|-------|------|-------|-------------|-----------------|
| [01_primeiro_robo](./01_primeiro_robo) | PrimeiroRobo | Iniciante | `Robot` | Anda para frente e para trás varrendo com o canhão |
| [02_sentinela](./02_sentinela) | Sentinela | Iniciante | `Robot` | Fica parado e escolhe a potência pela distância |
| [03_parede_simples](./03_parede_simples) | ParedeSimples | Iniciante | `Robot` | Contorna o campo rente às paredes |
| [04_perseguidor](./04_perseguidor) | Perseguidor | Intermediário | `AdvancedRobot` | Trava o radar e persegue o inimigo |
| [05_dancarino](./05_dancarino) | Dancarino | Intermediário | `AdvancedRobot` | Movimento lateral e desvio pela queda de energia |
| [06_cacador](./06_cacador) | Cacador | Intermediário | `AdvancedRobot` | Máquina de estados (busca → ataque) |
| [07_preditor](./07_preditor) | Preditor | Avançado | `AdvancedRobot` | Mira linear + órbita com wall smoothing |
| [08_anti_gravidade](./08_anti_gravidade) | AntiGravidade | Avançado | `AdvancedRobot` | Movimento por campo de forças (melee) |
| [09_mestre](./09_mestre) | Mestre | Avançado | `AdvancedRobot` | Anti-gravidade + mira linear + escolha de alvo |

## Trilha 2 — Exemplos do curso (pacote `alunos`)

Origem: [`robocode.md`](./robocode.md)

| Pasta | Robô | Classe base | Ideia principal |
|-------|------|-------------|-----------------|
| [10_meu_primeiro_robo](./10_meu_primeiro_robo) | MeuPrimeiroRobo | `Robot` | Primeiro robô: herança, `run()` e eventos |
| [11_espiral](./11_espiral) | Espiral | `AdvancedRobot` | `setXxx` × comandos bloqueantes, movimento em círculo |
| [12_torreta](./12_torreta) | Torreta | `AdvancedRobot` | Trava de radar e mira direta |
| [13_cauteloso](./13_cauteloso) | Cauteloso | `AdvancedRobot` | Eventos personalizados com `Condition` |
| [14_atirador_linear](./14_atirador_linear) | AtiradorLinear | `AdvancedRobot` | Mira linear com `Rules` e `Point2D` |
| [15_robo_completo](./15_robo_completo) | RoboCompleto | `AdvancedRobot` | Órbita, desvio, wall smoothing e mira linear |
| [16_juniorzinho](./16_juniorzinho) | Juniorzinho | `JuniorRobot` | A API mais simples do Robocode |
| [17_time_lider_soldado](./17_time_lider_soldado) | Lider + Soldado | `TeamRobot` | Time com troca de mensagens |
| [18_pintor](./18_pintor) | Pintor | `AdvancedRobot` | Depuração visual com `onPaint` |
| [19_memorioso](./19_memorioso) | Memorioso | `AdvancedRobot` | `static` × instância e gravação de arquivo |
| [20_robo_strategy](./20_robo_strategy) | RoboStrategy | `AdvancedRobot` | Padrão de projeto Strategy |
| [21_tank_royale_meu_bot](./21_tank_royale_meu_bot) | MeuBot | `Bot` (Tank Royale) | Primeiro bot na nova geração do Robocode |

## Como usar um robô no Robocode clássico

O Robocode identifica o robô pelo **nome completo** (`pacote.Classe`), então o arquivo `.class` precisa ficar numa pasta com o nome do pacote dentro de `robots/`.

**Opção 1 — Editor do próprio Robocode (mais simples)**

1. Abra o Robocode e vá em **Robot → Source Editor → File → New → Robot**.
2. Informe o nome da classe (ex.: `Sentinela`) e o pacote (`ensino` ou `alunos`, conforme a primeira linha do arquivo).
3. Cole o código da pasta do robô, salve (`Ctrl+S`) e compile (`Ctrl+B`).
4. Em **Battle → New**, escolha o robô e alguns adversários (`sample.Walls`, `sample.SpinBot`, `sample.Tracker`...) e clique em **Start Battle**.

**Opção 2 — Linha de comando**

```bash
# Dentro da pasta do robô (troque o caminho do Robocode pelo da sua instalação)
javac -cp ~/robocode/libs/robocode.jar -d ~/robocode/robots *.java
```

O `-d` cria automaticamente a subpasta do pacote (`robots/ensino/` ou `robots/alunos/`). Depois, no Robocode, use **Battle → New** normalmente.

> O robô **21 (Tank Royale)** é um programa independente e roda de outro jeito: veja o README da pasta dele.

## Exercícios gerais

1. Coloque cada robô para lutar contra o anterior da trilha. Quem vence? Por quê?
2. Escolha um robô e mude **uma** constante (distância, potência, ângulo). Rode 10 rounds antes e depois e compare.
3. Junte o movimento de um robô com a mira de outro (ex.: movimento do `Dancarino` + mira do `Preditor`).
