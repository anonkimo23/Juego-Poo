package game;

import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GameLoop implements ActionListener {

    private Timer timer;
    private GamePanel gamePanel;

    public GameLoop(GamePanel gamePanel) {

        this.gamePanel = gamePanel;

        // 16 ms ≈ 60 FPS
        timer = new Timer(16, this);
    }

    public void start() {
        timer.start();
    }

    public void stop() {
        timer.stop();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // actualizar lógica del juego
        gamePanel.updateGame();

        // redibujar pantalla
        gamePanel.repaint();
    }
}