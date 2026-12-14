/*
 * Arquivo:        Perseguidor.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       comandos não bloqueantes + execute(), classe utilitária Utils.
 */
package ensino;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;

/**
 * Perseguidor — nível INTERMEDIÁRIO.
 *
 * Estratégia: encontra o inimigo, TRAVA o radar nele, aponta o canhão com
 * precisão e se aproxima até ficar a cerca de 150 pixels de distância.
 *
 * Conceitos trabalhados:
 *  - AdvancedRobot: comandos NÃO bloqueantes (setAhead, setTurnRight...) +
 *    execute(), que permite fazer várias coisas no mesmo turno;
 *  - setAdjust...(true): corpo, canhão e radar girando de forma independente;
 *  - radar lock (trava de radar);
 *  - ângulo absoluto = heading do robô + bearing do inimigo;
 *  - Utils.normalRelativeAngleDegrees para girar sempre pelo caminho mais curto.
 */
public class Perseguidor extends AdvancedRobot {

    /** Distância (px) que o robô tenta manter do inimigo. */
    private static final double DISTANCIA_DESEJADA = 150;

    @Override
    public void run() {
        setColors(Color.RED, Color.BLACK, Color.RED);

        // Permite que canhão e radar girem independentemente do corpo.
        // Sem isso, girar o corpo também giraria o canhão e o radar.
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        while (true) {
            // Se o radar parou (perdemos o alvo), volta a varrer o campo inteiro
            if (getRadarTurnRemaining() == 0.0) {
                setTurnRadarRight(360);
            }
            execute();   // executa TODAS as ações agendadas neste turno
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Ângulo absoluto (0° = norte, sentido horário) do inimigo:
        // nosso heading + o bearing relativo informado pelo evento
        double absBearing = getHeading() + e.getBearing();

        // ---- RADAR LOCK ----
        // Giramos o radar até o inimigo; o fator 2 faz o radar "passar" um pouco
        // do alvo, o que mantém o inimigo sempre dentro do campo de visão.
        double giroRadar = Utils.normalRelativeAngleDegrees(absBearing - getRadarHeading());
        setTurnRadarRight(giroRadar * 2);

        // ---- MIRA ----
        // Quanto o canhão precisa girar para apontar para o inimigo
        double giroCanhao = Utils.normalRelativeAngleDegrees(absBearing - getGunHeading());
        setTurnGunRight(giroCanhao);

        // ---- MOVIMENTO ----
        setTurnRight(e.getBearing());                        // vira o corpo para o inimigo
        setAhead(e.getDistance() - DISTANCIA_DESEJADA);      // aproxima até a distância desejada
        // (se a distância for menor que a desejada, o valor é negativo e o robô recua)

        // ---- TIRO ----
        // Só atira se o canhão já estiver quase apontado (menos de 10°) e frio
        if (Math.abs(giroCanhao) < 10 && getGunHeat() == 0) {
            setFire(e.getDistance() < 200 ? 3 : 2);          // perto: tiro forte
        }
    }

    /**
     * Bateu na parede: recua para não ficar preso.
     */
    @Override
    public void onHitWall(HitWallEvent e) {
        setBack(100);
    }
}
