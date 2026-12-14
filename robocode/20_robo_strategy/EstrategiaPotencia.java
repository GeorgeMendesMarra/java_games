/*
 * Arquivo:        EstrategiaPotencia.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos: interface do padrão de projeto Strategy
 *                 (define O QUE fazer, sem dizer COMO).
 * Recursos:       interface.
 */
package alunos;

/**
 * Estratégia de potência de tiro (padrão de projeto Strategy).
 *
 * Uma interface define O QUE deve ser feito (calcular a potência),
 * e cada classe que a implementa define COMO. Assim o robô pode trocar
 * de estratégia sem mudar o próprio código.
 */
public interface EstrategiaPotencia {

    /**
     * Calcula a potência do tiro.
     *
     * @param distancia    distância até o inimigo, em pixels
     * @param minhaEnergia energia atual do nosso robô
     * @return potência entre 0,1 e 3,0
     */
    double calcular(double distancia, double minhaEnergia);
}
