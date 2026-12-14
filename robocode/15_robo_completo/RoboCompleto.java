/*
 * Arquivo:        RoboCompleto.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       métodos com uma responsabilidade cada, static × instância.
 */
package alunos;

import robocode.*;
import robocode.util.Utils;
import java.awt.Color;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

/**
 * RoboCompleto — Exemplo 6 do material "Robocode para Alunos de Java" (1 contra 1).
 *
 * Estratégia:
 *  - radar travado no inimigo;
 *  - orbita em volta dele (movimento perpendicular) mantendo uma distância ideal;
 *  - inverte o sentido da órbita quando percebe que o inimigo atirou;
 *  - evita paredes antecipadamente (wall smoothing);
 *  - mira com previsão linear.
 *
 * Conceitos trabalhados:
 *  - organização em métodos pequenos, cada um com uma responsabilidade;
 *  - constantes (static final);
 *  - atributo static que sobrevive entre rounds × atributos de instância;
 *  - eventos de fim de round e de vitória.
 */
public class RoboCompleto extends AdvancedRobot {

    // ---- Constantes (static final): fáceis de ajustar e de ler ----
    private static final double DISTANCIA_IDEAL = 300;   // distância desejada do inimigo
    private static final double MARGEM_PAREDE   = 40;    // folga para as bordas
    private static final double TAMANHO_VARA    = 140;   // "antena" que olha à frente

    // ---- Estado do robô ----
    private int direcao = 1;                    // +1 = orbita horário, -1 = anti-horário
    private double energiaAnteriorInimigo = 100;

    // Variável ESTÁTICA: sobrevive entre rounds (variáveis de instância são zeradas,
    // porque o Robocode cria um objeto novo do robô a cada round)
    private static int tirosDisparados = 0;

    @Override
    public void run() {
        setColors(new Color(30, 30, 120), Color.CYAN, Color.WHITE);
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setAdjustRadarForRobotTurn(true);

        // Reinicia o estado a cada round (a instância é nova, mas deixamos explícito)
        energiaAnteriorInimigo = 100;
        direcao = 1;

        // Gira o radar até achar o inimigo; depois o onScannedRobot assume
        while (true) {
            turnRadarRightRadians(Double.POSITIVE_INFINITY);
        }
    }

    /**
     * A cada scan o robô faz as três tarefas, cada uma em seu próprio método.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        double anguloAbsoluto = getHeadingRadians() + e.getBearingRadians();

        travarRadar(anguloAbsoluto);
        mover(e, anguloAbsoluto);
        mirarEAtirar(e, anguloAbsoluto);
    }

    // =========================================================
    //  RADAR
    // =========================================================

    /** Mantém o radar oscilando em cima do inimigo (fator 2 = "passar" do alvo). */
    private void travarRadar(double anguloAbsoluto) {
        double giro = Utils.normalRelativeAngle(anguloAbsoluto - getRadarHeadingRadians());
        setTurnRadarRightRadians(giro * 2);
    }

    // =========================================================
    //  MOVIMENTO
    // =========================================================

    /** Órbita em volta do inimigo, com troca de sentido ao detectar tiro. */
    private void mover(ScannedRobotEvent e, double anguloAbsoluto) {
        // Se a energia do inimigo caiu entre 0,1 e 3,0, ele provavelmente ATIROU.
        // Trocamos de sentido para que a bala (mirada onde estaríamos) erre.
        double queda = energiaAnteriorInimigo - e.getEnergy();
        if (queda > 0.09 && queda <= 3.0) {
            direcao = -direcao;
        }
        energiaAnteriorInimigo = e.getEnergy();

        // Órbita: o ideal é andar a 90° da direção do inimigo.
        // Ajustamos um pouco para aproximar (se longe) ou afastar (se perto).
        double ajuste = (e.getDistance() > DISTANCIA_IDEAL) ? 0.25 : -0.25;  // em radianos
        double anguloDesejado = anguloAbsoluto + direcao * (Math.PI / 2 - ajuste);

        // Corrige o ângulo para não entrar em parede
        anguloDesejado = suavizarParede(anguloDesejado, direcao);

        // Aplica: vira para o ângulo desejado e anda
        setTurnRightRadians(Utils.normalRelativeAngle(anguloDesejado - getHeadingRadians()));
        setAhead(100);
    }

    /**
     * Wall smoothing: "olha" TAMANHO_VARA pixels à frente no ângulo desejado.
     * Se o ponto cair fora da área segura, gira o ângulo aos poucos até ficar dentro.
     *
     * @param angulo  ângulo desejado (radianos)
     * @param sentido para que lado girar a correção (+1 ou -1)
     * @return ângulo corrigido
     */
    private double suavizarParede(double angulo, int sentido) {
        Rectangle2D.Double areaSegura = new Rectangle2D.Double(
                MARGEM_PAREDE, MARGEM_PAREDE,
                getBattleFieldWidth()  - 2 * MARGEM_PAREDE,
                getBattleFieldHeight() - 2 * MARGEM_PAREDE);

        int tentativas = 0;   // trava de segurança contra laço infinito
        while (!areaSegura.contains(
                    getX() + Math.sin(angulo) * TAMANHO_VARA,
                    getY() + Math.cos(angulo) * TAMANHO_VARA)
                && tentativas++ < 100) {
            angulo += sentido * 0.05;   // gira ~3° e testa de novo
        }
        return angulo;
    }

    // =========================================================
    //  MIRA E TIRO
    // =========================================================

    /** Mira linear (mesma ideia do AtiradorLinear) e tiro. */
    private void mirarEAtirar(ScannedRobotEvent e, double anguloAbsoluto) {
        double potencia = escolherPotencia(e);
        double velocidadeBala = Rules.getBulletSpeed(potencia);

        // Posição atual do inimigo
        double inimigoX = getX() + e.getDistance() * Math.sin(anguloAbsoluto);
        double inimigoY = getY() + e.getDistance() * Math.cos(anguloAbsoluto);

        // Predição linear: move o inimigo "virtual" tick a tick até a bala alcançá-lo
        double previstoX = inimigoX, previstoY = inimigoY;
        double tempo = 0;
        while ((++tempo) * velocidadeBala < Point2D.distance(getX(), getY(), previstoX, previstoY)) {
            previstoX += Math.sin(e.getHeadingRadians()) * e.getVelocity();
            previstoY += Math.cos(e.getHeadingRadians()) * e.getVelocity();
            previstoX = Math.max(18, Math.min(getBattleFieldWidth()  - 18, previstoX));
            previstoY = Math.max(18, Math.min(getBattleFieldHeight() - 18, previstoY));
        }

        double anguloAteAlvo = Math.atan2(previstoX - getX(), previstoY - getY());
        setTurnGunRightRadians(Utils.normalRelativeAngle(anguloAteAlvo - getGunHeadingRadians()));

        // Atira com canhão frio, quase alinhado e com energia suficiente
        if (getGunHeat() == 0 && Math.abs(getGunTurnRemaining()) < 5 && getEnergy() > 0.5) {
            setFire(potencia);
            tirosDisparados++;
        }
    }

    /** Escolhe a potência pela distância, pela nossa energia e pela energia do inimigo. */
    private double escolherPotencia(ScannedRobotEvent e) {
        double p = (e.getDistance() < 200) ? 3.0 : (e.getDistance() < 450 ? 2.0 : 1.0);
        if (getEnergy() < 20) p = Math.min(p, 1.0);
        // Não precisa gastar mais do que o necessário para matar o alvo
        // (dano ≈ 4 × potência para potência ≤ 1).
        p = Math.min(p, Math.max(0.1, e.getEnergy() / 4));
        return p;
    }

    // =========================================================
    //  OUTROS EVENTOS
    // =========================================================

    /** Encostou na parede: inverte a órbita. */
    @Override
    public void onHitWall(HitWallEvent e) {
        direcao = -direcao;
    }

    /** Venceu o round: dancinha da vitória. */
    @Override
    public void onWin(WinEvent e) {
        for (int i = 0; i < 30; i++) {
            turnRight(30);
            turnLeft(30);
        }
    }

    /** Fim do round: mostra no console o total acumulado (variável static). */
    @Override
    public void onRoundEnded(RoundEndedEvent e) {
        out.println("Tiros disparados até agora na batalha: " + tirosDisparados);
    }
}
