/*
 * Arquivo:        ParedeSimples.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de Robot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       atributos de estado, operador %.
 */
package ensino;

import robocode.*;
import java.awt.Color;

/**
 * ParedeSimples — nível INICIANTE.
 *
 * Estratégia: vai até a parede mais próxima e passa a CONTORNAR o campo
 * andando rente às bordas, com o canhão virado para o centro. Quem anda
 * pela borda só pode ser atacado por um dos lados.
 *
 * Conceitos trabalhados:
 *  - atributos (variáveis de estado) que guardam informação entre métodos;
 *  - leitura do tamanho do campo (getBattleFieldWidth/Height);
 *  - operador resto (%) para alinhar o corpo em múltiplos de 90°;
 *  - tratamento de colisão com outro robô (onHitRobot).
 */
public class ParedeSimples extends Robot {

    /** Maior dimensão do campo: andar essa distância garante chegar até a borda. */
    private double tamanhoLado;

    /** true enquanto o robô está no meio de um movimento ao longo da parede. */
    private boolean andando;

    @Override
    public void run() {
        // Cores: corpo, canhão, radar
        setColors(Color.BLACK, Color.RED, Color.WHITE);

        // Usa o maior lado do campo para que um único ahead() chegue até a parede
        tamanhoLado = Math.max(getBattleFieldWidth(), getBattleFieldHeight());

        // Alinha o corpo com um múltiplo de 90° (norte, leste, sul ou oeste).
        // Ex.: heading 130° → 130 % 90 = 40 → vira 40° à esquerda → fica em 90° (leste).
        turnLeft(getHeading() % 90);

        // Vai até a parede à frente
        andando = true;
        ahead(tamanhoLado);
        andando = false;

        // Aponta o canhão para dentro do campo e vira o corpo ao longo da parede
        turnGunRight(90);
        turnRight(90);

        // Laço principal: percorre uma parede inteira e dobra o canto
        while (true) {
            andando = true;
            ahead(tamanhoLado);   // anda até o canto (a parede para o robô)
            andando = false;
            turnRight(90);        // dobra o canto e segue pela próxima parede
        }
    }

    /**
     * Inimigo detectado: atira com potência média.
     */
    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(2);

        // Se estamos parados (dobrando o canto), pedimos uma nova varredura:
        // assim o radar pode ver outro inimigo logo em seguida.
        if (!andando) {
            scan();
        }
    }

    /**
     * Colidimos com outro robô: desviamos para não ficar preso.
     */
    @Override
    public void onHitRobot(HitRobotEvent e) {
        // Bearing entre -90° e 90° significa que o outro robô está à nossa frente
        if (e.getBearing() > -90 && e.getBearing() < 90) {
            back(100);   // está na frente: recuamos
        } else {
            ahead(100);  // está atrás: avançamos
        }
    }
}
