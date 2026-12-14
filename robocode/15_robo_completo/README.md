# RoboCompleto

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 6 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`RoboCompleto.java`](./RoboCompleto.java) |

## Estratégia (1 contra 1)

- Radar travado no inimigo.
- **Órbita:** anda perpendicular ao inimigo tentando manter 300 px de distância.
- **Desvio:** inverte o sentido da órbita quando percebe que o inimigo atirou (queda de energia entre 0,1 e 3).
- **Wall smoothing:** "olha" 140 px à frente e corrige a rota antes de chegar à parede.
- **Mira linear**, igual à do [`AtiradorLinear`](../14_atirador_linear).

## Conceitos trabalhados

- **Métodos pequenos com uma responsabilidade:** `travarRadar`, `mover`, `suavizarParede`, `mirarEAtirar`, `escolherPotencia`.
- **Constantes `static final`:** `DISTANCIA_IDEAL`, `MARGEM_PAREDE`, `TAMANHO_VARA`.
- **`static` × instância:** `tirosDisparados` é `static` e acumula durante a batalha toda; os outros atributos recomeçam a cada round.
- **Eventos de fim:** `onWin` (dancinha da vitória) e `onRoundEnded`.

## Como funciona

| Método | Responsabilidade |
|--------|------------------|
| `onScannedRobot` | Chama as três tarefas na ordem: radar, movimento, mira |
| `mover` | Detecta tiro, calcula o ângulo da órbita (±0,25 rad para aproximar ou afastar) e anda |
| `suavizarParede` | Gira o ângulo 0,05 rad por vez até o ponto à frente cair dentro da área segura |
| `escolherPotencia` | Distância + energia própria + não gastar mais que o necessário para matar o alvo |
| `onHitWall` | Inverte a órbita |

## Como rodar

Nome `RoboCompleto`, pacote `alunos`. É um bom "chefão" para os alunos enfrentarem com seus próprios robôs. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Calcule o tempo até a bala inimiga chegar (`distância / Rules.getBulletSpeed(queda)`) e só inverta perto desse momento.
2. Troque a mira linear por mira circular.
3. Grave `tirosDisparados` num arquivo ao fim da batalha (veja o [`Memorioso`](../19_memorioso)).
