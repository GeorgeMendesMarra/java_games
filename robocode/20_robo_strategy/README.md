# RoboStrategy

| Origem | Classe base | Pacote | Arquivos |
|--------|-------------|--------|----------|
| Seção 16 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`RoboStrategy.java`](./RoboStrategy.java), [`EstrategiaPotencia.java`](./EstrategiaPotencia.java), [`PotenciaPorDistancia.java`](./PotenciaPorDistancia.java) |

## Objetivo

Exemplo para a aula de **padrões de projeto**. O robô não sabe *como* a potência do tiro é calculada: ele só conhece a interface `EstrategiaPotencia`. Para mudar o comportamento, basta trocar a implementação, sem mexer no resto do robô.

```
EstrategiaPotencia (interface)
        ▲
        │ implements
PotenciaPorDistancia
        ▲
        │ usa (atributo do tipo da interface)
RoboStrategy
```

## Conceitos trabalhados

- **Interface** e **implementação**.
- **Polimorfismo:** a variável é do tipo da interface e o objeto é da classe concreta.
- **"Programe para a interface, não para a implementação."**
- **Uma classe pública por arquivo:** no `robocode.md` tudo estava num só arquivo; aqui cada tipo ganhou seu próprio `.java`.

## Como funciona

| Arquivo | Papel |
|---------|-------|
| `EstrategiaPotencia.java` | Define o método `calcular(distancia, minhaEnergia)` |
| `PotenciaPorDistancia.java` | 3 (perto), 2 (médio) ou 1 (longe); no máximo 0,5 com energia abaixo de 15 |
| `RoboStrategy.java` | Varre com o radar e, ao ver alguém, atira com a potência que a estratégia devolver |

## Como rodar

Compile os três arquivos juntos, no pacote `alunos`:

```bash
javac -cp ~/robocode/libs/robocode.jar -d ~/robocode/robots *.java
```

No editor do Robocode, crie cada arquivo com o nome da sua classe. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Crie `PotenciaPorEnergia` (potência proporcional à energia do robô) e troque a estratégia sem alterar mais nada.
2. Faça o mesmo para o movimento: `EstrategiaMovimento` com `MovimentoParado` e `MovimentoLateral`.
3. Troque de estratégia durante a batalha (por exemplo, quando a energia cair abaixo de 30).
