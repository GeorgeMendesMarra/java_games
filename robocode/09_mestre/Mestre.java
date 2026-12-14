/*
 * Arquivo:        Mestre.java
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
 * Mestre — nível AVANÇADO (melee).
 *
 * Estratégia: junta as técnicas anteriores.
 *  - Movimento: anti-gravidade (igual ao AntiGravidade).
 *  - Memória: guarda posição, direção, velocidade e energia de cada inimigo.
 *  - Alvo: a cada turno escolhe o inimigo MAIS PRÓXIMO.
 *  - Mira: linear (igual ao Preditor) no alvo escolhido.
 *
 * Conceitos trabalhados:
 *  - separação de responsabilidades: run() só chama mover(), atirar() e execute();
 *  - onScannedRobot apenas ATUALIZA dados; as decisões ficam nos outros métodos;
 *  - busca do menor valor em uma coleção (escolherAlvo).
 */
public class Mestre extends AdvancedRobot {

    /** Ficha de cada inimigo, atualizada a cada scan. */
    private static class Inimigo {
        String nome;
        double x, y;                                   // última posição conhecida
        double direcao, velocidade, energia, distancia;
    }

    /** Inimigos conhecidos, indexados pelo nome. */
    private final Map<String, Inimigo> inimigos = new HashMap<>();

    /** Intensidade da repulsão da anti-gravidade. */
    private static final double FORCA = 100000;

    @Override
    public void run() {
        setColors(Color.BLACK, Color.RED, Color.ORANGE);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        // A cada turno: varre, move, mira/atira e executa tudo junto
        while (true) {
            setTurnRadarRight(Double.POSITIVE_INFINITY);
            mover();
            atirar();
            execute();
        }
    }

    /**
     * Escolhe o inimigo mais próximo.
     *
     * @return o inimigo mais perto, ou null se ainda não conhecemos ninguém
     */
    private Inimigo escolherAlvo() {
        Inimigo melhor = null;
        for (Inimigo in : inimigos.values()) {
            // Recalcula a distância atual, pois nos movemos desde o último scan
            in.distancia = Math.hypot(in.x - getX(), in.y - getY());
            if (melhor == null || in.distancia < melhor.distancia) {
                melhor = in;
            }
        }
        return melhor;
    }

    /**
     * Mira com previsão linear no alvo escolhido e atira se estiver alinhado.
     */
    private void atirar() {
        Inimigo alvo = escolherAlvo();
        if (alvo == null) return;   // ninguém à vista ainda

        // Potência pela distância, limitada a 1/4 da nossa energia
        double potencia = alvo.distancia < 200 ? 3.0 : (alvo.distancia < 500 ? 2.0 : 1.0);
        potencia = Math.max(0.1, Math.min(potencia, getEnergy() / 4));
        double velocidadeBala = 20 - 3 * potencia;

        // Mira linear (mesma ideia do Preditor): simula o alvo turno a turno
        double previstoX = alvo.x;
        double previstoY = alvo.y;
        double turnos = 0;
        double limiteX = getBattleFieldWidth() - 18;    // 18 px = metade do tanque
        double limiteY = getBattleFieldHeight() - 18;

        while ((++turnos) * velocidadeBala
                < Math.hypot(previstoX - getX(), previstoY - getY())) {
            previstoX += Math.sin(alvo.direcao) * alvo.velocidade;
            previstoY += Math.cos(alvo.direcao) * alvo.velocidade;
            // Mantém a previsão dentro do campo
            previstoX = Math.max(18, Math.min(limiteX, previstoX));
            previstoY = Math.max(18, Math.min(limiteY, previstoY));
        }

        double mira = Math.atan2(previstoX - getX(), previstoY - getY());
        setTurnGunRightRadians(Utils.normalRelativeAngle(mira - getGunHeadingRadians()));

        if (getGunHeat() == 0 && Math.abs(getGunTurnRemainingRadians()) < 0.1) {
            setFire(potencia);
        }
    }

    /**
     * Anti-gravidade: soma a repulsão dos inimigos e das paredes
     * e anda na direção resultante (explicação completa no AntiGravidade).
     */
    private void mover() {
        double forcaX = 0, forcaY = 0;

        // Repulsão de cada inimigo (inverso do quadrado da distância)
        for (Inimigo in : inimigos.values()) {
            double dx = getX() - in.x;
            double dy = getY() - in.y;
            double dist = Math.max(1, Math.hypot(dx, dy));
            double forca = FORCA / (dist * dist);
            forcaX += forca * dx / dist;
            forcaY += forca * dy / dist;
        }

        // Repulsão das quatro paredes
        double x = Math.max(1, getX());
        double y = Math.max(1, getY());
        double sobraX = Math.max(1, getBattleFieldWidth() - getX());
        double sobraY = Math.max(1, getBattleFieldHeight() - getY());
        forcaX += FORCA / (x * x) - FORCA / (sobraX * sobraX);
        forcaY += FORCA / (y * y) - FORCA / (sobraY * sobraY);

        // Vai na direção da força resultante, de frente ou de ré
        double angulo = Math.atan2(forcaX, forcaY);
        double giro = Utils.normalRelativeAngle(angulo - getHeadingRadians());
        int sentido = 1;
        if (Math.abs(giro) > Math.PI / 2) {
            giro = Utils.normalRelativeAngle(giro + Math.PI);
            sentido = -1;
        }
        setTurnRightRadians(giro);
        setAhead(100 * sentido);
    }

    /**
     * Apenas atualiza a ficha do inimigo visto; as decisões ficam em mover() e atirar().
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double absBearing = getHeadingRadians() + e.getBearingRadians();

        Inimigo in = inimigos.computeIfAbsent(e.getName(), n -> new Inimigo());
        in.nome = e.getName();
        in.x = getX() + e.getDistance() * Math.sin(absBearing);
        in.y = getY() + e.getDistance() * Math.cos(absBearing);
        in.direcao = e.getHeadingRadians();
        in.velocidade = e.getVelocity();
        in.energia = e.getEnergy();
        in.distancia = e.getDistance();
    }

    /**
     * Inimigo destruído: sai do mapa (não repele mais e não pode ser escolhido como alvo).
     */
    @Override
    public void onRobotDeath(RobotDeathEvent e) {
        inimigos.remove(e.getName());
    }
}
