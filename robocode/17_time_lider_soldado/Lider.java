/*
 * Arquivo:        Lider.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de TeamRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 *                 Troca de mensagens entre objetos (robôs do mesmo time).
 * Recursos:       Serializable, try/catch de IOException.
 */
package alunos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.awt.geom.Point2D;

/**
 * Lider — Exemplo 8 do material "Robocode para Alunos de Java" (time com Soldado).
 *
 * Papel no time: fica varrendo com o radar e, quando vê um inimigo, calcula a
 * posição (x, y) dele e envia para TODOS os companheiros. Também atira.
 *
 * Conceitos trabalhados:
 *  - TeamRobot: robôs que trocam mensagens;
 *  - broadcastMessage com objeto Serializable (Point2D.Double);
 *  - isTeammate para evitar fogo amigo;
 *  - tratamento de exceção (IOException).
 */
public class Lider extends TeamRobot {

    @Override
    public void run() {
        setColors(Color.RED, Color.BLACK, Color.RED);

        // O radar gira independentemente do canhão
        setAdjustRadarForGunTurn(true);

        while (true) {
            turnRadarRight(360);   // varre sem parar
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Não atira nem reporta companheiros de time!
        if (isTeammate(e.getName())) {
            return;
        }

        // Calcula a posição absoluta do inimigo no campo
        double anguloAbsoluto = Math.toRadians(getHeading() + e.getBearing());
        double x = getX() + e.getDistance() * Math.sin(anguloAbsoluto);
        double y = getY() + e.getDistance() * Math.cos(anguloAbsoluto);

        try {
            // broadcastMessage envia a TODOS os companheiros.
            // O objeto precisa ser Serializable (Point2D.Double é).
            broadcastMessage(new Point2D.Double(x, y));
        } catch (java.io.IOException ex) {
            out.println("Falha ao enviar: " + ex.getMessage());
        }

        // O próprio líder também atira: aponta o canhão e dispara
        double giro = Utils.normalRelativeAngleDegrees(getHeading() + e.getBearing() - getGunHeading());
        turnGunRight(giro);
        fire(2);
    }
}
