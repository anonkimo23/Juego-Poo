package game;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import java.io.File;
import java.util.ArrayList;

import entities.Player;
import objects.*;
import level.*;

public class GamePanel extends JPanel implements KeyListener {

    // ===== MENU =====
    private boolean menu = true;

    // ===== NIVEL =====
    private int currentLevel = 1;

    // ===== TAMAÑO =====
    private final int WIDTH = 800;
    private final int HEIGHT = 600;

    // ===== VIDAS =====
    private int lives = 3;

    // ===== SPAWN =====
    private final int spawnX = 100;
    private final int spawnY = 200;

    // ===== OBJETOS =====
    private Player player;
    private Enemy enemy;
    private GameLoop loop;

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;

    private Goal goal;

    // ===== IMAGENES =====
    private BufferedImage menuBackground;
    private BufferedImage level1Background;
    private BufferedImage level2Background;

    public GamePanel() {

        setPreferredSize(new Dimension(WIDTH, HEIGHT));

        setFocusable(true);

        addKeyListener(this);

        player = new Player(spawnX, spawnY);

        // ===== MENU =====

        try {

            menuBackground = ImageIO.read(
                new File("assets/menu.png")
            );

        } catch (Exception e) {

            System.out.println("Error cargando menu.png");

            e.printStackTrace();
        }

        // ===== NIVEL 1 =====

        try {

            level1Background = ImageIO.read(
                new File("assets/nivel1.png")
            );

        } catch (Exception e) {

            System.out.println("Error cargando nivel1.png");

            e.printStackTrace();
        }

        // ===== NIVEL 2 =====

        try {

            level2Background = ImageIO.read(
                new File("assets/nivel2.png")
            );

        } catch (Exception e) {

            System.out.println("Error cargando nivel2.png");

            e.printStackTrace();
        }

        loop = new GameLoop(this);
    }

    // ===== CARGAR NIVELES =====

    private void loadLevel(int level) {

        enemy = null;

        if (level == 1) {

            Level1 lvl = new Level1();

            platforms = lvl.getPlatforms();
            obstacles = lvl.getObstacles();
            goal = lvl.getGoal();
        }

        if (level == 2) {

            Level2 lvl = new Level2();

            platforms = lvl.getPlatforms();
            obstacles = lvl.getObstacles();
            goal = lvl.getGoal();
        }

        if (level == 3) {

            Level3 lvl = new Level3();

            platforms = lvl.getPlatforms();
            obstacles = lvl.getObstacles();
            goal = lvl.getGoal();
        }

        if (level == 4) {

            Level4 lvl = new Level4();

            platforms = lvl.getPlatforms();
            obstacles = lvl.getObstacles();
            goal = lvl.getGoal();
        }

        if (level == 5) {

            Level5 lvl = new Level5();

            platforms = lvl.getPlatforms();
            obstacles = lvl.getObstacles();
            goal = lvl.getGoal();
        }

        if (level == 6) {

            Level6 lvl = new Level6();

            platforms = lvl.getPlatforms();
            obstacles = lvl.getObstacles();
            goal = lvl.getGoal();

            enemy = new Enemy(600, 100);
        }

        player = new Player(spawnX, spawnY);
    }

    // ===== INICIAR =====

    public void startGame() {
        loop.start();
    }

    // ===== UPDATE =====

    public void updateGame() {

        if (menu) {
            return;
        }

        // mover obstáculos
        for (Obstacle o : obstacles) {
            o.update();
        }

        // mover enemigo
        if (enemy != null) {
            enemy.update(player.getX(), player.getY());
        }

        // actualizar jugador
        player.update();

        // ===== COLISION CON PLATAFORMAS =====

        for (Platform p : platforms) {

            boolean falling = player.getVelY() >= 0;

            boolean horizontal =
                    player.getX() + player.getSize() > p.getX() &&
                    player.getX() < p.getX() + p.getWidth();

            boolean crossedPlatform =
                    player.getPrevY() + player.getSize() <= p.getY() &&
                    player.getY() + player.getSize() >= p.getY();

            if (falling && horizontal && crossedPlatform) {

                player.setY(p.getY() - player.getSize());

                player.setVelY(0);

                player.setOnGround(true);

                player.resetJumps();
            }
        }

        // ===== COLISION CON OBSTACULOS =====

        for (Obstacle o : obstacles) {

            if (player.getX() < o.getX() + o.getWidth() &&
                player.getX() + player.getSize() > o.getX() &&
                player.getY() < o.getY() + o.getHeight() &&
                player.getY() + player.getSize() > o.getY()) {

                loseLife();

                break;
            }
        }

        // ===== COLISION CON ENEMIGO =====

        if (enemy != null) {

            if (player.getX() < enemy.getX() + enemy.getSize() &&
                player.getX() + player.getSize() > enemy.getX() &&
                player.getY() < enemy.getY() + enemy.getSize() &&
                player.getY() + player.getSize() > enemy.getY()) {

                loseLife();
            }
        }

        // ===== META =====

        if (player.getX() < goal.getX() + goal.getWidth() &&
            player.getX() + player.getSize() > goal.getX() &&
            player.getY() < goal.getY() + goal.getHeight() &&
            player.getY() + player.getSize() > goal.getY()) {

            currentLevel++;

            if (currentLevel > 6) {

                System.out.println("🎉 GANASTE TODO EL JUEGO 🎉");

                loop.stop();

            } else {

                loadLevel(currentLevel);
            }
        }
    }

    // ===== PERDER VIDA =====

    private void loseLife() {

        lives--;

        if (lives > 0) {

            player = new Player(spawnX, spawnY);

        } else {

            System.out.println("GAME OVER");

            loop.stop();
        }
    }

    // ===== DIBUJAR =====

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // ===== MENU =====

        if (menu) {

            if (menuBackground != null) {

                g.drawImage(
                    menuBackground,
                    0,
                    0,
                    WIDTH,
                    HEIGHT,
                    null
                );
            }

            // ===== TITULO =====

            g.setFont(new Font("Trebuchet MS", Font.BOLD, 52));

            g.setColor(new Color(0, 0, 0, 180));
            g.drawString("MINI RED BALL", 224, 104);

            g.setColor(Color.WHITE);
            g.drawString("MINI RED BALL", 220, 100);

            // ===== OPCIONES =====

            g.setFont(new Font("Trebuchet MS", Font.BOLD, 30));

            g.setColor(new Color(0, 0, 0, 170));

            g.drawString("1 - Nivel 1", 294, 204);
            g.drawString("2 - Nivel 2", 294, 249);
            g.drawString("3 - Nivel 3", 294, 294);
            g.drawString("4 - Nivel 4", 294, 339);
            g.drawString("5 - Nivel 5", 294, 384);
            g.drawString("6 - Nivel 6", 294, 429);

            g.setColor(new Color(255, 230, 150));

            g.drawString("1 - Nivel 1", 290, 200);
            g.drawString("2 - Nivel 2", 290, 245);
            g.drawString("3 - Nivel 3", 290, 290);
            g.drawString("4 - Nivel 4", 290, 335);
            g.drawString("5 - Nivel 5", 290, 380);
            g.drawString("6 - Nivel 6", 290, 425);

            // ===== SUBTITULO =====

            g.setFont(new Font("Arial", Font.PLAIN, 18));

            g.setColor(new Color(0, 0, 0, 160));
            g.drawString("Selecciona un nivel", 286, 486);

            g.setColor(Color.WHITE);
            g.drawString("Selecciona un nivel", 282, 482);

            return;
        }

        // ===== FONDOS =====

        if (currentLevel == 1 && level1Background != null) {

            g.drawImage(
                level1Background,
                0,
                0,
                WIDTH,
                HEIGHT,
                null
            );

        } else if (currentLevel == 2 && level2Background != null) {

            g.drawImage(
                level2Background,
                0,
                0,
                WIDTH,
                HEIGHT,
                null
            );

        } else {

            if (currentLevel == 3) {
                g.setColor(new Color(70, 70, 120));
            }

            if (currentLevel == 4) {
                g.setColor(new Color(180, 90, 90));
            }

            if (currentLevel == 5) {
                g.setColor(new Color(40, 40, 40));
            }

            if (currentLevel == 6) {
                g.setColor(new Color(90, 0, 0));
            }

            g.fillRect(0, 0, WIDTH, HEIGHT);
        }

        // ===== PLATAFORMAS =====

        for (Platform p : platforms) {
            p.draw(g);
        }

        // ===== OBSTACULOS =====

        for (Obstacle o : obstacles) {
            o.draw(g);
        }

        // ===== ENEMIGO =====

        if (enemy != null) {
            enemy.draw(g);
        }

        // ===== META =====

        goal.draw(g);

        // ===== JUGADOR =====

        player.draw(g);

        // ===== HUD =====

        g.setColor(Color.WHITE);

        g.setFont(new Font("Arial", Font.BOLD, 20));

        g.drawString("Vidas: " + lives, 10, 25);

        g.drawString("Nivel: " + currentLevel, 10, 50);

        g.drawString("ESC - Menu", 10, 75);
    }

    // ===== CONTROLES =====

    @Override
    public void keyPressed(KeyEvent e) {

        // ===== MENU =====

        if (menu) {

            if (e.getKeyCode() == KeyEvent.VK_1) {

                currentLevel = 1;
                loadLevel(1);
                menu = false;
            }

            if (e.getKeyCode() == KeyEvent.VK_2) {

                currentLevel = 2;
                loadLevel(2);
                menu = false;
            }

            if (e.getKeyCode() == KeyEvent.VK_3) {

                currentLevel = 3;
                loadLevel(3);
                menu = false;
            }

            if (e.getKeyCode() == KeyEvent.VK_4) {

                currentLevel = 4;
                loadLevel(4);
                menu = false;
            }

            if (e.getKeyCode() == KeyEvent.VK_5) {

                currentLevel = 5;
                loadLevel(5);
                menu = false;
            }

            if (e.getKeyCode() == KeyEvent.VK_6) {

                currentLevel = 6;
                loadLevel(6);
                menu = false;
            }

            return;
        }

        // ===== MOVIMIENTO =====

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            player.moveRight();
        }

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            player.moveLeft();
        }

        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            player.jump();
        }

        // ===== MENU =====

        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {

            menu = true;

            lives = 3;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_RIGHT ||
            e.getKeyCode() == KeyEvent.VK_LEFT) {

            player.stop();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}