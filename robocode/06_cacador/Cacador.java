/*
 * Arquivo:        Cacador.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 *                 Organizado como máquina de estados (enum Estado).
 * Recursos:       enum (Java 5+), Math.min / Math.max.
 */
package ensino;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;

/**
 * Cacador — nível INTERMEDIÁRIO.
 *
 * Estratégia: funciona como uma MÁQUINA DE ESTADOS com dois modos:
 *  - BUSCA: gira e anda procurando alguém;
 *  - ATAQUE: persegue e atira no alvo.
 * Se ficar mais de 5 turnos sem ver ninguém, volta para BUSCA.
 * A potência do tiro é proporcional à própria energia, para o robô não
 * "se matar" atirando demais quando está fraco.
 *
 * Conceitos trabalhados:
 *  - enum para representar estados;
 *  - contador de turnos;
 *  - Math.min / Math.max para limitar valores a um intervalo.
 */
public class Cacador extends AdvancedRobot {

    /** Estados possíveis do robô. */
    private enum Estado { BUSCA, ATAQUE }

    /** Estado atual (começa procurando). */
    private Estado estado = Estado.BUSCA;

    /** Quantos turnos se passaram desde a última vez que vimos um inimigo. */
    private int turnosSemVer = 0;

    @Override
    public void run() {
        setColors(Color.GREEN, Color.BLACK, Color.GREEN);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        while (true) {
            turnosSemVer++;   // cada volta do laço é um turno

            // Mais de 5 turnos sem ver ninguém: perdemos o alvo, voltamos a procurar
            if (turnosSemVer > 5) {
                estado = Estado.BUSCA;
            }

            if (estado == Estado.BUSCA) {
                // Gira radar e corpo e anda um pouco para encontrar um alvo
                setTurnRadarRight(360);
                setTurnRight(30);
                setAhead(60);
            }
            // No estado ATAQUE quem comanda é o onScannedRobot
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Viu alguém: entra no modo ataque e zera o contador
        estado = Estado.ATAQUE;
        turnosSemVer = 0;

        double absBearing = getHeadingRadians() + e.getBearingRadians();

        // Radar travado no alvo
        setTurnRadarRightRadians(
            2 * Utils.normalRelativeAngle(absBearing - getRadarHeadingRadians()));

        // Persegue mantendo cerca de 200 px de distância
        setTurnRightRadians(e.getBearingRadians());
        setAhead(e.getDistance() - 200);

        // Mira direta: aponta o canhão para onde o inimigo está agora
        double giro = Utils.normalRelativeAngle(absBearing - getGunHeadingRadians());
        setTurnGunRightRadians(giro);

        // ---- POTÊNCIA CONFORME A ENERGIA ----
        // Energia 100 → potência 3 (máximo); energia 10 → potência 1; energia 2 → 0,2.
        double potencia = Math.min(3.0, getEnergy() / 10.0);
        potencia = Math.max(0.1, potencia);   // 0,1 é a menor potência permitida

        // Atira se o canhão está frio e quase alinhado (0,15 rad ≈ 8,6°)
        if (getGunHeat() == 0 && Math.abs(giro) < 0.15) {
            setFire(potencia);
        }
    }

    /**
     * Colidimos com alguém: aproveitamos que está colado e atiramos forte.
     */
    @Override
    public void onHitRobot(HitRobotEvent e) {
        setFire(3);
    }
}
