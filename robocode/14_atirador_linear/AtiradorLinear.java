/*
 * Arquivo:        AtiradorLinear.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       classe Rules, Point2D, método privado auxiliar.
 */
package alunos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.awt.geom.Point2D;

/**
 * AtiradorLinear — Exemplo 5 do material "Robocode para Alunos de Java".
 *
 * Estratégia: supõe que o inimigo continuará na mesma direção e velocidade
 * e calcula o ponto onde a bala e o inimigo vão se encontrar (mira linear).
 * Fica parado; o foco deste robô é a MIRA.
 *
 * Conceitos trabalhados:
 *  - trigonometria (sin, cos, atan2) no sistema de ângulos do Robocode;
 *  - simulação por iteração (laço while);
 *  - classe Rules (fórmulas oficiais do jogo) e Point2D;
 *  - método auxiliar privado (escolherPotencia).
 */
public class AtiradorLinear extends AdvancedRobot {

    /** Metade do tamanho do tanque (36 px): o centro do inimigo não chega mais perto da parede. */
    private static final double MARGEM = 18;

    @Override
    public void run() {
        setColors(Color.MAGENTA, Color.BLACK, Color.WHITE);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);

        // Gira o radar até achar alguém; depois o onScannedRobot trava o radar
        while (true) {
            turnRadarRightRadians(Double.POSITIVE_INFINITY);
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double potencia = escolherPotencia(e.getDistance());

        // Velocidade da bala depende da potência: 20 - 3 * potência.
        double velocidadeBala = Rules.getBulletSpeed(potencia);

        // Posição ATUAL do inimigo (x usa seno, y usa cosseno, pois 0 rad = norte)
        double anguloAbsoluto = getHeadingRadians() + e.getBearingRadians();
        double inimigoX = getX() + e.getDistance() * Math.sin(anguloAbsoluto);
        double inimigoY = getY() + e.getDistance() * Math.cos(anguloAbsoluto);

        // Dados de movimento do inimigo
        double rumoInimigo = e.getHeadingRadians();
        double velInimigo  = e.getVelocity();

        // SIMULAÇÃO: avança o tempo um tick de cada vez, movendo um inimigo
        // "virtual", até que a bala (que anda velocidadeBala px/tick) alcance o ponto.
        double previstoX = inimigoX;
        double previstoY = inimigoY;
        double tempo = 0;

        while ((++tempo) * velocidadeBala < Point2D.distance(getX(), getY(), previstoX, previstoY)) {
            previstoX += Math.sin(rumoInimigo) * velInimigo;
            previstoY += Math.cos(rumoInimigo) * velInimigo;

            // Se o ponto previsto saiu da arena, "prendemos" na borda
            // (o inimigo não pode ir além das paredes).
            previstoX = Math.max(MARGEM, Math.min(getBattleFieldWidth()  - MARGEM, previstoX));
            previstoY = Math.max(MARGEM, Math.min(getBattleFieldHeight() - MARGEM, previstoY));
        }

        // Ângulo (bússola) até o ponto previsto, normalizado entre 0 e 2π
        double anguloAteAlvo = Utils.normalAbsoluteAngle(
                Math.atan2(previstoX - getX(), previstoY - getY()));

        // Gira o canhão até lá pelo caminho mais curto
        setTurnGunRightRadians(Utils.normalRelativeAngle(anguloAteAlvo - getGunHeadingRadians()));

        // Trava de radar (igual ao Exemplo 3, Torreta)
        double giroRadar = Utils.normalRelativeAngle(anguloAbsoluto - getRadarHeadingRadians());
        setTurnRadarRightRadians(giroRadar * 2);

        // Atira se o canhão está pronto e falta menos de 5° para alinhar
        if (getGunHeat() == 0 && Math.abs(getGunTurnRemaining()) < 5) {
            setFire(potencia);
        }
    }

    /**
     * Escolhe a potência pela distância: perto = tiro forte (a bala chega rápido de
     * qualquer forma), longe = tiro fraco e rápido (mais chance de acertar).
     *
     * @param distancia distância até o inimigo, em pixels
     * @return potência entre 0,5 e 3,0
     */
    private double escolherPotencia(double distancia) {
        double p;
        if (distancia < 150)      p = 3.0;
        else if (distancia < 400) p = 2.0;
        else                      p = 1.0;

        // Economiza energia quando está fraco
        if (getEnergy() < 15) {
            p = Math.min(p, 0.5);
        }
        return p;
    }
}
