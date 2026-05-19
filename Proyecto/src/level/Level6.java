package level;

import java.util.ArrayList;

import objects.Platform;
import objects.Obstacle;
import objects.Goal;
import objects.Enemy;

public class Level6 {

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;
    private ArrayList<Enemy> enemies;

    private Goal goal;

    public Level6() {

        platforms = new ArrayList<>();
        obstacles = new ArrayList<>();
        enemies = new ArrayList<>();

        // ===== PLATAFORMAS =====

        // suelo
        platforms.add(new Platform(0, 540, 800, 40));

        // plataformas del recorrido
        platforms.add(new Platform(120, 450, 120, 20));
        platforms.add(new Platform(320, 380, 120, 20));
        platforms.add(new Platform(520, 300, 120, 20));
        platforms.add(new Platform(300, 200, 120, 20));
        platforms.add(new Platform(100, 120, 120, 20));

        // ===== OBSTÁCULOS =====

        obstacles.add(new Obstacle(150, 520, 40, 20, 100, 250));

        obstacles.add(new Obstacle(400, 520, 40, 20, 350, 550));

        obstacles.add(new Obstacle(600, 520, 40, 20, 550, 720));

        obstacles.add(new Obstacle(550, 280, 40, 20, 520, 640));

        // ===== ENEMIGOS =====

        enemies.add(new Enemy(700, 480));

        // ===== META =====

        goal = new Goal(120, 60, 40, 60);
    }

    public ArrayList<Platform> getPlatforms() {
        return platforms;
    }

    public ArrayList<Obstacle> getObstacles() {
        return obstacles;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public Goal getGoal() {
        return goal;
    }
}