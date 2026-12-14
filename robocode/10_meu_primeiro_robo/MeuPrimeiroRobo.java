/*
 * Arquivo:        MeuPrimeiroRobo.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de Robot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       herança, @Override, laço while.
 */
package alunos;

import robocode.*;          // Robot, ScannedRobotEvent, HitByBulletEvent, HitWallEvent...
import java.awt.Color;      // para pintar o robô

/**
 * MeuPrimeiroRobo — Exemplo 1 do material "Robocode para Alunos de Java".
 *
 * Estratégia: anda de um lado para o outro girando o canhão
 * e atira em qualquer inimigo que o radar encontrar.
 *
 * Conceitos trabalhados: herança, método run(), laço infinito e eventos.
 * Classe base Robot: comandos BLOQUEANTES (cada um termina antes do próximo começar).
 */
public class MeuPrimeiroRobo extends Robot {

    /**
     * run() é chamado no início de cada round.
     * Quando run() termina, o robô para de agir, então usamos while (true).
     */
    @Override
    public void run() {
        // Cores: corpo, canhão, radar (opcional, mas ajuda a identificar o robô)
        setColors(Color.BLUE, Color.WHITE, Color.RED);

        while (true) {
            ahead(100);          // anda 100 px para frente (BLOQUEIA até terminar)
            turnGunRight(360);   // gira o canhão (e o radar junto) uma volta inteira
            back(100);           // anda 100 px para trás
            turnGunRight(360);   // outra volta de varredura
        }
    }

    /**
     * O radar passou por cima de um inimigo.
     * Como o canhão está girando junto com o radar, ele aponta para o inimigo agora.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(1);                 // dispara com potência 1 (equilibrada)
    }

    /**
     * Fomos atingidos por uma bala.
     * e.getBearing() é o ângulo (relativo ao nosso corpo) de onde veio o tiro.
     * Virar-se de lado em relação ao tiro nos afasta da linha de fogo.
     */
    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        turnLeft(90 - e.getBearing());
    }

    /**
     * Bateu na parede: recua um pouco para sair do canto.
     */
    @Override
    public void onHitWall(HitWallEvent e) {
        back(50);
    }
}
