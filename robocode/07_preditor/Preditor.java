/*
 * Arquivo:        Preditor.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       métodos privados auxiliares, Point2D, Rectangle2D.
 */
package ensino;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

/**
 * Preditor — nível AVANÇADO.
 *
 * Estratégia:
 *  1. Calcula a posição exata (x, y) do inimigo a partir da distância e do ângulo.
 *  2. Supõe que ele continuará com a mesma velocidade e direção e SIMULA,
 *     turno a turno, onde ele estará quando a bala chegar (mira linear).
 *  3. Mira nesse ponto futuro, e não no ponto atual.
 *  4. Orbita o inimigo, inverte o sentido quando detecta um tiro e evita
 *     as paredes com "wall smoothing".
 *
 * Conceitos trabalhados:
 *  - trigonometria (seno, cosseno, atan2) no sistema de ângulos do Robocode;
 *  - simulação com laço while;
 *  - métodos auxiliares privados (suavizarParede, irParaAngulo);
 *  - classes da API Java (Point2D, Rectangle2D).
 */
public class Preditor extends AdvancedRobot {

    /** Energia do inimigo no último scan (para detectar tiros). */
    private double energiaInimigo = 100;

    /** Sentido da órbita: 1 ou -1. */
    private int direcao = 1;

    /** Área segura do campo (longe das paredes), criada no início do round. */
    private Rectangle2D.Double campo;

    @Override
    public void run() {
        setColors(new Color(30, 30, 120), Color.CYAN, Color.WHITE);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        // Retângulo onde o centro do robô pode ficar sem encostar nas paredes.
        // O tanque mede 36x36 px, então o centro precisa ficar a 18 px da borda.
        campo = new Rectangle2D.Double(
            18, 18, getBattleFieldWidth() - 36, getBattleFieldHeight() - 36);

        // Gira o radar "infinitamente" até achar o primeiro alvo;
        // depois o onScannedRobot assume o controle do radar.
        setTurnRadarRightRadians(Double.POSITIVE_INFINITY);

        while (true) {
            execute();
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double distancia = e.getDistance();
        double absBearing = getHeadingRadians() + e.getBearingRadians();

        // ===== 1. RADAR LOCK =====
        setTurnRadarRightRadians(
            2 * Utils.normalRelativeAngle(absBearing - getRadarHeadingRadians()));

        // ===== 2. MOVIMENTO: ÓRBITA + DETECÇÃO DE TIRO =====
        double queda = energiaInimigo - e.getEnergy();
        if (queda > 0 && queda <= 3.0) {
            direcao = -direcao;              // inimigo atirou: troca o sentido da órbita
        }
        energiaInimigo = e.getEnergy();

        // Ângulo desejado: perpendicular ao inimigo (90° = PI/2), o que gera a órbita
        double destino = absBearing + direcao * Math.PI / 2;
        destino = suavizarParede(destino);   // corrige se for bater na parede
        irParaAngulo(destino);

        // ===== 3. POTÊNCIA DO TIRO =====
        double potencia = distancia < 200 ? 3.0 : (distancia < 500 ? 2.0 : 1.0);
        // Nunca gasta mais de 1/4 da própria energia em um tiro
        potencia = Math.max(0.1, Math.min(potencia, getEnergy() / 4));
        double velocidadeBala = 20 - 3 * potencia;   // fórmula oficial do Robocode

        // ===== 4. MIRA LINEAR =====
        // Posição atual do inimigo no plano cartesiano.
        // No Robocode 0 rad = norte e o ângulo cresce no sentido horário,
        // por isso x usa SENO e y usa COSSENO (o contrário da matemática da escola).
        double inimigoX = getX() + distancia * Math.sin(absBearing);
        double inimigoY = getY() + distancia * Math.cos(absBearing);

        double direcaoInimigo = e.getHeadingRadians();
        double velocidadeInimigo = e.getVelocity();

        // Simula a posição futura do inimigo turno a turno, até que a distância
        // percorrida pela bala alcance a distância até o ponto previsto.
        double previstoX = inimigoX;
        double previstoY = inimigoY;
        double turnos = 0;

        while ((++turnos) * velocidadeBala
                < Point2D.distance(getX(), getY(), previstoX, previstoY)) {

            // A cada turno o inimigo anda "velocidade" pixels na direção dele
            previstoX += Math.sin(direcaoInimigo) * velocidadeInimigo;
            previstoY += Math.cos(direcaoInimigo) * velocidadeInimigo;

            // O inimigo não pode sair do campo: limitamos a previsão às bordas
            if (!campo.contains(previstoX, previstoY)) {
                previstoX = Math.max(campo.getMinX(), Math.min(campo.getMaxX(), previstoX));
                previstoY = Math.max(campo.getMinY(), Math.min(campo.getMaxY(), previstoY));
                break;
            }
        }

        // Ângulo do nosso robô até o ponto previsto (atan2(dx, dy) no sistema do Robocode)
        double anguloMira = Math.atan2(previstoX - getX(), previstoY - getY());
        setTurnGunRightRadians(Utils.normalRelativeAngle(anguloMira - getGunHeadingRadians()));

        // ===== 5. TIRO =====
        // Atira se o canhão está frio e falta pouco giro para alinhar (0,1 rad ≈ 5,7°)
        if (getGunHeat() == 0 && Math.abs(getGunTurnRemainingRadians()) < 0.1) {
            setFire(potencia);
        }
    }

    /**
     * Wall smoothing: se andar nesse ângulo nos levaria contra a parede,
     * vamos girando o ângulo aos poucos em direção ao centro até o caminho ficar livre.
     *
     * @param angulo ângulo desejado (radianos)
     * @return ângulo corrigido que não leva à parede nos próximos 160 px
     */
    private double suavizarParede(double angulo) {
        // Ângulo do robô até o centro do campo
        double paraCentro = Math.atan2(
            campo.getCenterX() - getX(), campo.getCenterY() - getY());

        int tentativas = 0;   // trava de segurança contra laço infinito
        // Testa um ponto 160 px à frente; enquanto estiver fora da área segura, corrige
        while (!campo.contains(getX() + Math.sin(angulo) * 160,
                               getY() + Math.cos(angulo) * 160) && tentativas++ < 40) {
            double diferenca = Utils.normalRelativeAngle(paraCentro - angulo);
            angulo += Math.signum(diferenca) * 0.05;   // gira ~3° em direção ao centro
        }
        return angulo;
    }

    /**
     * Vai na direção do ângulo escolhido pelo caminho mais curto:
     * se o ângulo está "atrás" do robô, anda de ré em vez de dar meia-volta.
     *
     * @param angulo direção absoluta desejada (radianos)
     */
    private void irParaAngulo(double angulo) {
        double giro = Utils.normalRelativeAngle(angulo - getHeadingRadians());
        int sentido = 1;

        // Mais de 90° de giro? Então é mais rápido virar o "traseiro" e andar de ré
        if (Math.abs(giro) > Math.PI / 2) {
            giro = Utils.normalRelativeAngle(giro + Math.PI);
            sentido = -1;
        }
        setTurnRightRadians(giro);
        setAhead(100 * sentido);
    }
}
