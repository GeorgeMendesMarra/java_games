/*
 * Arquivo:        Sentinela.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de Robot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       constantes static final, if / else if / else.
 */
package ensino;

import robocode.*;
import java.awt.Color;

/**
 * Sentinela — nível INICIANTE.
 *
 * Estratégia: fica PARADO no lugar, girando o canhão em passos curtos para
 * varrer o campo sem parar. Ao ver um inimigo, escolhe a potência do tiro
 * de acordo com a distância: quanto mais perto, mais forte.
 *
 * Conceitos trabalhados:
 *  - decisão com if / else if / else;
 *  - uso dos dados do evento (e.getDistance());
 *  - relação entre potência do tiro, dano e chance de acerto.
 *
 * Limitação: por ficar parado, é um alvo fácil para robôs que preveem a posição.
 */
public class Sentinela extends Robot {

    /** Distância (em pixels) abaixo da qual o inimigo é considerado "perto". */
    private static final double PERTO = 150;

    /** Distância (em pixels) abaixo da qual o inimigo é considerado "médio". */
    private static final double MEDIO = 400;

    @Override
    public void run() {
        // Cores: corpo, canhão, radar
        setColors(Color.DARK_GRAY, Color.ORANGE, Color.YELLOW);

        while (true) {
            // O radar está preso ao canhão: girar o canhão também gira o radar.
            // Giros curtos de 10° fazem uma varredura contínua e constante,
            // e permitem que o evento onScannedRobot aconteça com frequência.
            turnGunRight(10);
        }
    }

    /**
     * Inimigo detectado: atira com potência proporcional à proximidade.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double distancia = e.getDistance();

        // De perto é mais fácil acertar, então vale gastar mais energia no tiro.
        if (distancia < PERTO) {
            fire(3);             // potência máxima: muito dano
        } else if (distancia < MEDIO) {
            fire(2);             // potência média
        } else {
            fire(1);             // de longe economizamos energia (bala mais rápida, menos dano)
        }
    }

    /**
     * Um robô encostou em nós: está colado, então descarregamos um tiro forte nele.
     */
    @Override
    public void onHitRobot(HitRobotEvent e) {
        fire(3);
    }
}
