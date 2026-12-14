/*
 * Arquivo:        Juniorzinho.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de JuniorRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       campos herdados no lugar de objetos de evento, constantes int de cor.
 */
package alunos;

import robocode.*;

/**
 * Juniorzinho — Exemplo 7 do material "Robocode para Alunos de Java".
 *
 * Usa JuniorRobot, a API mais simples do Robocode:
 *  - os eventos NÃO recebem parâmetros;
 *  - os dados ficam em campos herdados, como scannedDistance, scannedAngle,
 *    hitByBulletBearing etc.;
 *  - os valores são inteiros (int), sem radianos.
 *
 * Estratégia: anda para frente e para trás varrendo com o canhão; ao ver alguém,
 * aponta o canhão para ele e atira forte se estiver perto.
 */
public class Juniorzinho extends JuniorRobot {

    @Override
    public void run() {
        // Cores: corpo, canhão, radar, bala, arco de scan.
        // ATENÇÃO: no JuniorRobot as cores são números inteiros (int), e não
        // objetos java.awt.Color. Use as constantes da própria classe:
        // black, white, red, orange, yellow, green, blue, purple, brown, gray.
        setColors(purple, black, blue, red, white);

        while (true) {
            ahead(100);          // anda 100 px
            turnGunRight(360);   // varre o campo
            back(100);           // volta
            turnGunRight(360);   // varre de novo
        }
    }

    /**
     * Sem parâmetros: consultamos os campos herdados para saber do inimigo.
     */
    @Override
    public void onScannedRobot() {
        // scannedAngle é o ângulo absoluto do inimigo; apontamos o canhão para ele.
        turnGunTo(scannedAngle);

        // scannedDistance: perto = tiro forte; longe = tiro fraco.
        if (scannedDistance < 200) {
            fire(3);
        } else {
            fire(1);
        }
    }

    /**
     * Levou um tiro: anda 100 px virando para ficar de lado em relação ao atirador.
     */
    @Override
    public void onHitByBullet() {
        // hitByBulletBearing: de onde veio o tiro, relativo ao corpo
        turnAheadLeft(100, 90 - hitByBulletBearing);
    }

    /**
     * Bateu na parede: recua.
     */
    @Override
    public void onHitWall() {
        back(50);
    }
}
