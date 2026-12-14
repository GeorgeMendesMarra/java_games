/*
 * Arquivo:        MeuBot.java
 * Versão do Java: Java 11 ou superior (exigência da Bot API do Robocode
 *                 Tank Royale).
 * Paradigma:      Orientado a Objetos (herança de Bot) + Orientado a Eventos
 *                 (o jogo chama os métodos on...() quando algo acontece).
 *                 Dentro de cada método, a lógica é imperativa.
 *                 O bot é um programa independente (cliente) que conversa
 *                 com o servidor do jogo por WebSocket.
 * Recursos:       método main, BotInfo lido de arquivo JSON.
 */
import dev.robocode.tankroyale.botapi.*;
import dev.robocode.tankroyale.botapi.events.*;

/**
 * MeuBot — exemplo mínimo para o Robocode TANK ROYALE (a nova geração do Robocode).
 *
 * É o equivalente ao primeiro robô do Robocode clássico, mas:
 *  - a classe base é Bot (e não Robot/AdvancedRobot);
 *  - o bot é um PROGRAMA INDEPENDENTE, com seu próprio main(), que se conecta
 *    ao servidor do jogo por WebSocket;
 *  - os dados do bot (nome, versão, autores...) ficam no arquivo MeuBot.json;
 *  - os ângulos seguem a matemática (0° = leste, sentido anti-horário).
 *
 * Atenção: a API do Tank Royale ainda evolui entre versões. Confira os nomes
 * exatos dos métodos na documentação da versão que você instalar.
 */
public class MeuBot extends Bot {

    /** Ponto de entrada: cria o bot e o conecta ao servidor. */
    public static void main(String[] args) {
        new MeuBot().start();    // conecta ao servidor e entra na batalha
    }

    /** O construtor lê nome, autor, versão etc. do arquivo JSON. */
    MeuBot() {
        super(BotInfo.fromFile("MeuBot.json"));
    }

    @Override
    public void run() {
        // isRunning() vira false quando o round termina
        while (isRunning()) {
            forward(100);       // anda 100 unidades para frente
            turnGunLeft(360);   // varre o campo com o canhão (o radar acompanha)
            back(100);          // anda 100 unidades para trás
            turnGunLeft(360);   // varre de novo
        }
    }

    /** Equivalente ao onScannedRobot do Robocode clássico. */
    @Override
    public void onScannedBot(ScannedBotEvent e) {
        fire(1);                // tiro de potência 1
    }
}
