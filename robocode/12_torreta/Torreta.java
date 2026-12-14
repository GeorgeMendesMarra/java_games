/*
 * Arquivo:        Torreta.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       ângulos em radianos, classe utilitária Utils.
 */
package alunos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;

/**
 * Torreta — Exemplo 3 do material "Robocode para Alunos de Java".
 *
 * Estratégia: fica PARADA no lugar e rastreia o inimigo com o radar travado,
 * apontando o canhão diretamente para ele.
 * Ideal para 1 contra 1 (com vários inimigos o radar "pula" de alvo em alvo).
 *
 * Conceitos trabalhados:
 *  - radar lock (trava de radar);
 *  - setAdjust...(true) para desacoplar corpo, canhão e radar;
 *  - ângulos relativos e absolutos, em radianos;
 *  - Utils.normalRelativeAngle.
 */
public class Torreta extends AdvancedRobot {

    @Override
    public void run() {
        setColors(Color.DARK_GRAY, Color.RED, Color.WHITE);

        // Desacopla as três partes: cada uma gira de forma independente.
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        // Gira o radar infinitamente até achar alguém.
        // Depois de achar, onScannedRobot passa a controlar o radar a cada tick.
        while (true) {
            turnRadarRightRadians(Double.POSITIVE_INFINITY);
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // 1) Direção da bússola (absoluta) até o inimigo, em radianos.
        double anguloAbsoluto = getHeadingRadians() + e.getBearingRadians();

        // 2) TRAVA DE RADAR: quanto o radar precisa girar para ficar apontado
        //    ao inimigo? Multiplicamos por 2 para "ultrapassar" um pouco o alvo.
        //    Assim o radar oscila em cima dele e nunca o perde de vista.
        double giroRadar = Utils.normalRelativeAngle(anguloAbsoluto - getRadarHeadingRadians());
        setTurnRadarRightRadians(giroRadar * 2);

        // 3) MIRA DIRETA: gira o canhão exatamente para onde o inimigo está agora.
        double giroCanhao = Utils.normalRelativeAngle(anguloAbsoluto - getGunHeadingRadians());
        setTurnGunRightRadians(giroCanhao);

        // 4) Só atira se o canhão está frio E já quase alinhado (menos de 3 graus de erro).
        if (getGunHeat() == 0 && Math.abs(giroCanhao) < Math.toRadians(3)) {
            setFire(2);
        }
        // Não precisamos chamar execute() aqui: o comando bloqueante do laço de run()
        // (turnRadarRightRadians) executa tudo o que foi agendado a cada tick.
    }
}
