/*
 * Arquivo:        Memorioso.java
 * Versão do Java: Java 8 ou superior (exigência do Robocode 1.9.x;
 *                 compilado também com Java 21).
 * Paradigma:      Orientado a Objetos (herança de AdvancedRobot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 * Recursos:       try-with-resources (Java 7+), static × instância, arquivos.
 */
package alunos;

import robocode.*;
import java.io.*;

/**
 * Memorioso — Exemplo 10 do material "Robocode para Alunos de Java".
 *
 * Objetivo: mostrar como o robô guarda informação.
 *  - Atributos de INSTÂNCIA são zerados a cada round (o Robocode cria um objeto novo).
 *  - Atributos ESTÁTICOS persistem durante toda a batalha.
 *  - Arquivos só podem ser gravados pela API getDataFile (pasta própria do robô,
 *    com cota de aproximadamente 200 KB).
 *
 * Conceitos trabalhados:
 *  - static × instância;
 *  - gravação de arquivo com RobocodeFileOutputStream;
 *  - try-with-resources e tratamento de IOException.
 */
public class Memorioso extends AdvancedRobot {

    /** Acertos no round atual: volta a 0 a cada round. */
    private int acertosNoRound = 0;

    /** Acertos na batalha inteira: static, então acumula entre os rounds. */
    private static int acertosTotais = 0;

    @Override
    public void run() {
        while (true) {
            ahead(100);
            turnGunRight(360);   // varre o campo
            back(100);
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        fire(1);
    }

    /**
     * Nossa bala acertou alguém: atualiza os dois contadores.
     */
    @Override
    public void onBulletHit(BulletHitEvent e) {
        acertosNoRound++;
        acertosTotais++;
    }

    /**
     * Fim do round: compara os dois contadores no console do robô.
     */
    @Override
    public void onRoundEnded(RoundEndedEvent e) {
        out.println("Acertos neste round: " + acertosNoRound
                + " | acertos na batalha: " + acertosTotais);
    }

    /**
     * Fim da batalha: grava as estatísticas em um arquivo na pasta de dados do robô.
     */
    @Override
    public void onBattleEnded(BattleEndedEvent e) {
        // O try-with-resources fecha o arquivo automaticamente, mesmo se der erro.
        try (PrintStream saida = new PrintStream(
                new RobocodeFileOutputStream(getDataFile("estatisticas.txt")))) {
            saida.println("Acertos totais: " + acertosTotais);
        } catch (IOException ex) {
            out.println("Não foi possível salvar: " + ex.getMessage());
        }
    }
}
