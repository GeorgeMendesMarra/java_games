/*
 * Arquivo:        Soldado.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de TeamRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 *                 Troca de mensagens entre objetos (robôs do mesmo time).
 * Recursos:       instanceof e cast.
 */
package alunos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.awt.geom.Point2D;

/**
 * Soldado — Exemplo 8 do material "Robocode para Alunos de Java" (time com Lider).
 *
 * Papel no time: anda para frente e para trás enquanto espera mensagens.
 * Quando o Lider envia as coordenadas de um inimigo, aponta o canhão para lá e atira.
 *
 * Conceitos trabalhados:
 *  - recebimento de mensagens (onMessageReceived);
 *  - instanceof e cast para descobrir o tipo do objeto recebido;
 *  - cálculo do ângulo até um ponto com atan2.
 */
public class Soldado extends TeamRobot {

    @Override
    public void run() {
        setColors(Color.ORANGE, Color.BLACK, Color.ORANGE);

        while (true) {
            ahead(80);
            back(80);   // movimento simples enquanto espera mensagens
        }
    }

    /**
     * Chamado quando chega uma mensagem de um companheiro.
     */
    @Override
    public void onMessageReceived(MessageEvent e) {
        // A mensagem é um Object: verificamos se é mesmo um ponto antes de usar
        if (e.getMessage() instanceof Point2D.Double) {
            Point2D.Double alvo = (Point2D.Double) e.getMessage();

            // Ângulo da bússola (0° = norte) do nosso robô até o alvo
            double angulo = Math.toDegrees(Math.atan2(alvo.x - getX(), alvo.y - getY()));

            // Gira o canhão pelo caminho mais curto e atira
            turnGunRight(Utils.normalRelativeAngleDegrees(angulo - getGunHeading()));
            fire(1.5);
        }
    }

    /**
     * O próprio radar do Soldado também pode ver inimigos.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // Fogo amigo desativado: só atira se NÃO for companheiro
        if (!isTeammate(e.getName())) {
            fire(1);
        }
    }
}
