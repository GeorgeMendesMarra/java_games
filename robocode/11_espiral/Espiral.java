/*
 * Arquivo:        Espiral.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       comandos setXxx (agendados) × comandos bloqueantes.
 */
package alunos;

import robocode.*;
import java.awt.Color;

/**
 * Espiral — Exemplo 2 do material "Robocode para Alunos de Java".
 *
 * Estratégia: gira e anda ao mesmo tempo, descrevendo círculos, o que o torna
 * um alvo difícil para robôs com mira direta. Atira em quem passar na frente do radar.
 *
 * Conceitos trabalhados:
 *  - AdvancedRobot: diferença entre setXxx (só agenda) e comandos bloqueantes;
 *  - movimento contínuo combinando giro + deslocamento;
 *  - setMaxVelocity e sua relação com o raio do giro.
 */
public class Espiral extends AdvancedRobot {

    @Override
    public void run() {
        // Cores definidas uma a uma (alternativa ao setColors)
        setBodyColor(Color.ORANGE);
        setGunColor(Color.BLACK);
        setRadarColor(Color.YELLOW);

        while (true) {
            // Agenda um giro "praticamente infinito" para a direita.
            // Como é setXxx, NÃO bloqueia: apenas registra a intenção.
            setTurnRight(10000);

            // Limita a velocidade a 5 px/tick. Com velocidade menor, o giro do corpo
            // é mais fechado (lembre: giro máximo por tick = 10 − 0,75·|velocidade|).
            setMaxVelocity(5);

            // ahead() é BLOQUEANTE: ao chamá-lo, o robô executa TODOS os comandos
            // agendados (giro + movimento) juntos, tick a tick. O resultado é um círculo.
            ahead(10000);
        }
    }

    /**
     * Inimigo à vista: tiro de potência máxima.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(3);   // seguro porque, girando, o inimigo visto geralmente está perto
    }

    /**
     * Colidimos com outro robô: trocamos o sentido para nos desvencilhar.
     */
    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Bearing entre -90° e 90°: o inimigo está à nossa frente
        if (e.getBearing() > -90 && e.getBearing() < 90) {
            back(100);
        } else {
            ahead(100);
        }
    }
}
