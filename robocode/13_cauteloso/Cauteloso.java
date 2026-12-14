/*
 * Arquivo:        Cauteloso.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       classe interna anônima (Condition), operador ternário.
 */
package alunos;

import robocode.*;
import java.awt.Color;

/**
 * Cauteloso — Exemplo 4 do material "Robocode para Alunos de Java".
 *
 * Estratégia: começa no modo AGRESSIVO (anda em linha reta e atira forte).
 * Quando a energia fica abaixo de 30, um evento personalizado liga o modo
 * DEFENSIVO (zigue-zague e tiros fracos, para economizar energia).
 *
 * Conceitos trabalhados:
 *  - eventos personalizados com Condition, addCustomEvent e onCustomEvent;
 *  - classe interna anônima (que enxerga os métodos do robô, como getEnergy());
 *  - operador ternário (condição ? valor1 : valor2);
 *  - out.println para depuração.
 */
public class Cauteloso extends AdvancedRobot {

    /** Modo atual do robô: false = agressivo, true = defensivo. */
    private boolean modoDefensivo = false;

    @Override
    public void run() {
        setColors(Color.GREEN, Color.GREEN, Color.GREEN);

        // Registra um evento personalizado. A cada tick o jogo chama test();
        // quando ele retornar true, onCustomEvent() é acionado.
        // A classe interna anônima enxerga os métodos do robô, como getEnergy().
        addCustomEvent(new Condition("energiaBaixa") {
            @Override
            public boolean test() {
                return getEnergy() < 30;
            }
        });

        while (true) {
            if (modoDefensivo) {
                // Defensivo: anda em zigue-zague (gira 45° a cada volta do laço)
                setTurnRight(45);
                setAhead(150);
            } else {
                // Agressivo: anda em linha reta
                setAhead(200);
            }
            // Varre o ambiente. É bloqueante, então também executa
            // o movimento que foi agendado com setAhead/setTurnRight.
            turnGunRight(360);
        }
    }

    /**
     * Chamado quando a condição de algum evento personalizado é verdadeira.
     */
    @Override
    public void onCustomEvent(CustomEvent e) {
        // Podemos ter vários eventos personalizados; distinguimos pelo nome.
        if (e.getCondition().getName().equals("energiaBaixa")) {
            modoDefensivo = true;
            out.println("Energia baixa! Modo defensivo ativado.");  // aparece na janela do robô
        }
    }

    /**
     * Inimigo à vista: a potência depende do modo.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Economiza energia quando está fraco
        fire(modoDefensivo ? 0.5 : 2);
    }
}
