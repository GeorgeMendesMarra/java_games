package alunos;

import robocode.*;

/**
 * RoboStrategy — exemplo de refatoração com o padrão Strategy
 * (material "Robocode para Alunos de Java", aula de padrões de projeto).
 *
 * O robô não sabe COMO a potência é calculada: ele só conhece a interface
 * {@link EstrategiaPotencia}. Para mudar o comportamento, basta trocar a
 * implementação na linha do atributo (por exemplo, por uma nova classe
 * PotenciaPorEnergia), sem mexer no resto do robô.
 *
 * Conceitos trabalhados: interface, implementação, polimorfismo,
 * "programar para a interface e não para a implementação".
 */
public class RoboStrategy extends AdvancedRobot {

    // Programamos para a INTERFACE, não para a implementação.
    private final EstrategiaPotencia estrategia = new PotenciaPorDistancia();

    @Override
    public void run() {
        while (true) {
            turnRadarRight(360);   // varre o campo procurando inimigos
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        // A decisão da potência é delegada à estratégia
        double p = estrategia.calcular(e.getDistance(), getEnergy());
        fire(p);
    }
}
