/*
 * Arquivo:        Dancarino.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       atributos de estado, ângulos em radianos.
 */
package ensino;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;

/**
 * Dancarino — nível INTERMEDIÁRIO.
 *
 * Estratégia: move-se de LADO (perpendicular) em relação ao inimigo.
 * Quando a energia do inimigo cai entre 0,1 e 3,0, é sinal de que ele
 * acabou de atirar. Nesse instante o Dancarino inverte a direção, e a bala,
 * que foi mirada onde ele estava indo, erra.
 *
 * Conceitos trabalhados:
 *  - strafing (movimento lateral);
 *  - detecção de tiro inimigo pela queda de energia;
 *  - atributo de estado (direcao) alternando entre 1 e -1;
 *  - ângulos em RADIANOS (métodos ...Radians()).
 */
public class Dancarino extends AdvancedRobot {

    /** Energia do inimigo no scan anterior (começa com 100, a energia inicial). */
    private double energiaAnterior = 100;

    /** Sentido do movimento: 1 = frente, -1 = trás. */
    private int direcao = 1;

    @Override
    public void run() {
        setColors(Color.MAGENTA, Color.PINK, Color.WHITE);

        // Corpo, canhão e radar independentes
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        while (true) {
            // Sem alvo travado: volta a girar o radar
            if (getRadarTurnRemaining() == 0.0) {
                setTurnRadarRight(360);
            }
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Ângulo absoluto (em radianos) até o inimigo
        double absBearing = getHeadingRadians() + e.getBearingRadians();

        // Radar travado no inimigo (fator 2 para "passar" um pouco do alvo)
        setTurnRadarRightRadians(
            2 * Utils.normalRelativeAngle(absBearing - getRadarHeadingRadians()));

        // ---- DETECÇÃO DE TIRO ----
        // Atirar custa energia igual à potência (0,1 a 3,0).
        // Se a energia do inimigo caiu nesse intervalo, ele provavelmente disparou agora.
        double queda = energiaAnterior - e.getEnergy();
        if (queda > 0 && queda <= 3.0) {
            direcao = -direcao;           // inverte a direção para desviar da bala
        }
        energiaAnterior = e.getEnergy();  // guarda para comparar no próximo scan

        // ---- MOVIMENTO LATERAL ----
        // Bearing + 90° (PI/2) deixa o corpo perpendicular ao inimigo.
        // Andando para frente ou para trás, o robô "dança" de um lado para o outro.
        setTurnRightRadians(Utils.normalRelativeAngle(e.getBearingRadians() + Math.PI / 2));
        setAhead(150 * direcao);

        // ---- MIRA E TIRO ----
        setTurnGunRightRadians(Utils.normalRelativeAngle(absBearing - getGunHeadingRadians()));
        // Só atira com o canhão frio e se ainda tiver energia de sobra
        if (getGunHeat() == 0 && getEnergy() > 5) {
            setFire(2);
        }
    }

    /**
     * Bateu na parede: inverte o sentido do movimento.
     */
    @Override
    public void onHitWall(HitWallEvent e) {
        direcao = -direcao;
    }
}
