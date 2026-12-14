# Cauteloso

| Exemplo | Classe base | Pacote | Arquivo |
|---------|-------------|--------|---------|
| 4 do [`robocode.md`](../robocode.md) | `AdvancedRobot` | `alunos` | [`Cauteloso.java`](./Cauteloso.java) |

## Estratégia

Começa no modo **agressivo**: anda em linha reta e atira com potência 2. Quando a energia cai abaixo de 30, um **evento personalizado** ativa o modo **defensivo**: anda em zigue-zague e atira com potência 0,5 para economizar energia.

## Conceitos trabalhados

- **Eventos personalizados:** `Condition`, `addCustomEvent` e `onCustomEvent`.
- **Classe interna anônima:** `new Condition("energiaBaixa") { ... }` enxerga os métodos do robô, como `getEnergy()`.
- **Operador ternário:** `fire(modoDefensivo ? 0.5 : 2)`.
- **Depuração com `out.println`:** a mensagem aparece na janela do robô.

## Como funciona

1. Em `run()`, registra a condição `energiaBaixa`, cujo `test()` devolve `getEnergy() < 30`.
2. A cada tick o jogo chama `test()`; quando der `true`, chama `onCustomEvent`.
3. `onCustomEvent` verifica o nome da condição e liga `modoDefensivo`.
4. O laço de `run()` escolhe o movimento conforme o modo e varre com o canhão.

## Como rodar

Nome `Cauteloso`, pacote `alunos`. Para ver a mensagem, clique no nome do robô na lateral da batalha e abra o console. Instruções completas no [README da pasta de robôs](../README.md).

## Desafios

1. Crie um modo **fuga** para quando a energia estiver abaixo de 20.
2. Use um `enum Modo { ATAQUE, DEFESA, FUGA }` no lugar do `boolean`.
3. Remova a condição com `removeCustomEvent` depois que ela disparar e explique por que isso pode ser útil.
