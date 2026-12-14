/*
 * Arquivo:        PotenciaPorDistancia.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos: implementação concreta do padrão Strategy.
 *                 Dentro do método, a lógica é imperativa.
 * Recursos:       implements, @Override, operador ternário.
 */
package alunos;

/**
 * Implementação da estratégia: a potência diminui com a distância
 * e fica baixa quando o robô está com pouca energia.
 */
public class PotenciaPorDistancia implements EstrategiaPotencia {

    @Override
    public double calcular(double distancia, double minhaEnergia) {
        // Perto (< 200 px): 3 | médio (< 450 px): 2 | longe: 1
        double p = distancia < 200 ? 3 : distancia < 450 ? 2 : 1;

        // Com pouca energia, limita a 0,5 para não morrer de tanto atirar
        return minhaEnergia < 15 ? Math.min(p, 0.5) : p;
    }
}
