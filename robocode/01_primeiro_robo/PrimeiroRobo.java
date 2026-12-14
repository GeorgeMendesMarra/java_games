/*
 * Arquivo:        PrimeiroRobo.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de Robot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       herança, @Override, laço while.
 */
package ensino;

import robocode.*;          // Robot, ScannedRobotEvent, HitByBulletEvent...
import java.awt.Color;      // para escolher as cores do tanque

/**
 * PrimeiroRobo — nível INICIANTE.
 *
 * Estratégia: anda para frente e para trás e, entre um movimento e outro,
 * gira o canhão 360° para varrer o campo. Quando o radar encontra alguém, atira.
 *
 * Conceitos de Java/Robocode trabalhados:
 *  - herança: a classe estende {@link Robot} e herda todos os comandos do tanque;
 *  - sobrescrita de métodos (@Override): run() e os eventos on...();
 *  - laço infinito while (true) para o robô agir durante todo o round.
 *
 * Classe base Robot: os comandos são BLOQUEANTES, ou seja, ahead(100)
 * só termina depois que o tanque andou os 100 pixels.
 */
public class PrimeiroRobo extends Robot {

    /**
     * run() é o "main" do robô: o Robocode chama este método no início de cada round.
     * Se run() terminar, o robô fica parado, por isso usamos um laço infinito.
     */
    @Override
    public void run() {
        // Cores na ordem: corpo, canhão, radar
        setColors(Color.BLUE, Color.WHITE, Color.RED);

        // Laço principal: repete até o robô morrer ou o round acabar
        while (true) {
            ahead(100);          // anda 100 pixels para frente
            turnGunRight(360);   // gira o canhão uma volta completa (o radar gira junto e varre o campo)
            back(100);           // anda 100 pixels para trás
            turnGunRight(360);   // varre novamente
        }
    }

    /**
     * Evento chamado automaticamente quando o radar detecta um inimigo.
     * Como o radar está preso ao canhão, nesse momento o canhão aponta para o inimigo.
     *
     * @param e informações sobre o robô detectado (distância, energia, ângulo...)
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(1);                 // atira com potência 1 (tiro fraco, mas gasta pouca energia)
    }

    /**
     * Evento chamado quando levamos um tiro.
     *
     * @param e informações sobre a bala que nos atingiu
     */
    @Override
    public void onHitByBullet(HitByBulletEvent e) {
        // e.getBearing() é o ângulo de onde veio o tiro, relativo ao nosso corpo.
        // Ficando de lado (perpendicular) ao atirador, saímos da linha de fogo
        // quando voltarmos a andar para frente ou para trás.
        turnLeft(90 - e.getBearing());
    }
}
