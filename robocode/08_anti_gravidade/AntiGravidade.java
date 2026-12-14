/*
 * Arquivo:        AntiGravidade.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 *                 Usa um toque funcional: expressão lambda em computeIfAbsent.
 * Recursos:       classe interna estática, Map/HashMap com generics, lambda (Java 8+).
 */
package ensino;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

/**
 * AntiGravidade — nível AVANÇADO (ideal para batalhas MELEE, todos contra todos).
 *
 * Estratégia: cada inimigo e cada parede REPELE o robô com uma força
 * proporcional a 1 / distância². Somando todas as forças (como vetores),
 * obtemos a direção de fuga. O resultado é um movimento fluido que se afasta
 * de multidões e das paredes.
 *
 * Conceitos trabalhados:
 *  - classe interna estática (Inimigo) para agrupar dados;
 *  - coleções: Map&lt;String, Inimigo&gt; com computeIfAbsent;
 *  - soma de vetores (componentes x e y);
 *  - evento onRobotDeath para limpar dados de robôs destruídos.
 */
public class AntiGravidade extends AdvancedRobot {

    /** O que sabemos de cada inimigo: a última posição vista. */
    private static class Inimigo {
        double x, y;
    }

    /** Inimigos conhecidos. Chave = nome do inimigo (único na batalha). */
    private final Map<String, Inimigo> inimigos = new HashMap<>();

    /** Constante que regula a intensidade da repulsão. */
    private static final double FORCA = 100000;

    @Override
    public void run() {
        setColors(Color.YELLOW, Color.BLACK, Color.YELLOW);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        while (true) {
            setTurnRadarRight(Double.POSITIVE_INFINITY);   // radar sempre varrendo (vê todos)
            mover();                                       // recalcula a fuga a cada turno
            execute();
        }
    }

    /**
     * Soma as forças de todos os inimigos e das paredes e anda na direção resultante.
     */
    private void mover() {
        double forcaX = 0;
        double forcaY = 0;

        // ---- Repulsão dos inimigos ----
        for (Inimigo in : inimigos.values()) {
            double dx = getX() - in.x;               // vetor que aponta do inimigo até mim
            double dy = getY() - in.y;
            double dist = Math.max(1, Math.hypot(dx, dy));   // evita divisão por zero

            double forca = FORCA / (dist * dist);    // lei do inverso do quadrado
            forcaX += forca * dx / dist;             // dx/dist e dy/dist formam o vetor unitário
            forcaY += forca * dy / dist;
        }

        // ---- Repulsão das paredes (esquerda, direita, baixo, cima) ----
        double x = Math.max(1, getX());                                  // distância até a parede esquerda
        double y = Math.max(1, getY());                                  // distância até a parede de baixo
        double sobraX = Math.max(1, getBattleFieldWidth() - getX());     // até a parede direita
        double sobraY = Math.max(1, getBattleFieldHeight() - getY());    // até a parede de cima

        // Parede esquerda empurra para a direita (+), a direita empurra para a esquerda (-)...
        forcaX += FORCA / (x * x) - FORCA / (sobraX * sobraX);
        forcaY += FORCA / (y * y) - FORCA / (sobraY * sobraY);

        // Ângulo da força resultante (atan2(x, y) porque 0 = norte no Robocode)
        double angulo = Math.atan2(forcaX, forcaY);

        // Escolhe frente ou ré, o que exigir menos giro
        double giro = Utils.normalRelativeAngle(angulo - getHeadingRadians());
        int sentido = 1;
        if (Math.abs(giro) > Math.PI / 2) {
            giro = Utils.normalRelativeAngle(giro + Math.PI);
            sentido = -1;
        }
        setTurnRightRadians(giro);
        setAhead(100 * sentido);
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double absBearing = getHeadingRadians() + e.getBearingRadians();

        // Atualiza (ou cria, se for a primeira vez) o registro do inimigo
        Inimigo in = inimigos.computeIfAbsent(e.getName(), n -> new Inimigo());
        in.x = getX() + e.getDistance() * Math.sin(absBearing);
        in.y = getY() + e.getDistance() * Math.cos(absBearing);

        // Mira direta no último inimigo visto (versão simples; o Mestre melhora isso)
        setTurnGunRightRadians(Utils.normalRelativeAngle(absBearing - getGunHeadingRadians()));
        if (getGunHeat() == 0 && Math.abs(getGunTurnRemainingRadians()) < 0.15) {
            setFire(e.getDistance() < 250 ? 3 : 1.5);
        }
    }

    /**
     * Inimigo destruído: remove do mapa para não sermos repelidos por um "fantasma".
     */
    @Override
    public void onRobotDeath(RobotDeathEvent e) {
        inimigos.remove(e.getName());
    }
}
