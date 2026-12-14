/*
 * Arquivo:        Pintor.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       Graphics2D (Java 2D), String.format.
 */
package alunos;

import robocode.*;
import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Pintor — Exemplo 9 do material "Robocode para Alunos de Java".
 *
 * Objetivo: mostrar VISUALMENTE onde o robô "acha" que o inimigo está.
 * É um robô de depuração: não atira, só desenha.
 * Para ver o desenho, clique no nome do robô na lateral da janela de batalha
 * e depois no botão "Paint".
 *
 * Conceitos trabalhados:
 *  - evento onPaint e a classe Graphics2D (a mesma do Java Swing);
 *  - cores com transparência (canal alfa);
 *  - String.format para formatar números.
 */
public class Pintor extends AdvancedRobot {

    /** Última posição conhecida do inimigo. */
    private double inimigoX, inimigoY;

    /** Só desenhamos depois de ver o inimigo pelo menos uma vez. */
    private boolean viuInimigo = false;

    @Override
    public void run() {
        while (true) {
            turnRadarRight(360);   // apenas varre o campo
        }
    }

    /**
     * Guarda a posição (x, y) do inimigo visto.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double ang = Math.toRadians(getHeading() + e.getBearing());
        inimigoX = getX() + e.getDistance() * Math.sin(ang);
        inimigoY = getY() + e.getDistance() * Math.cos(ang);
        viuInimigo = true;
    }

    /**
     * Chamado a cada quadro. Usa o sistema de coordenadas da arena
     * (origem no canto INFERIOR esquerdo, y crescendo para cima).
     */
    @Override
    public void onPaint(Graphics2D g) {
        if (!viuInimigo) return;

        // Círculo vermelho semitransparente (alfa 100 de 255) ao redor do inimigo
        g.setColor(new Color(255, 0, 0, 100));
        g.fillOval((int) inimigoX - 30, (int) inimigoY - 30, 60, 60);

        // Linha amarela do nosso robô até o inimigo
        g.setColor(Color.YELLOW);
        g.drawLine((int) getX(), (int) getY(), (int) inimigoX, (int) inimigoY);

        // Texto com a distância, sem casas decimais
        g.setColor(Color.WHITE);
        double dist = Math.hypot(inimigoX - getX(), inimigoY - getY());
        g.drawString(String.format("%.0f px", dist), (int) inimigoX + 35, (int) inimigoY);
    }
}
