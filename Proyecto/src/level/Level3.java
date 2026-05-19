package level;

import java.util.ArrayList;

import objects.Platform;
import objects.Obstacle;
import objects.Goal;

public class Level3 {

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;

    private Goal goal;

    public Level3() {

        platforms = new ArrayList<>();
        obstacles = new ArrayList<>();

        // ===== PLATAFORMAS =====

        // suelo
        platforms.add(new Platform(0, 540, 800, 40));

        // plataformas flotantes
        platforms.add(new Platform(100, 450, 100, 20));
        platforms.add(new Platform(260, 380, 100, 20));
        platforms.add(new Platform(420, 310, 100, 20));
        platforms.add(new Platform(580, 240, 100, 20));

        // plataformas extra
        platforms.add(new Platform(320, 180, 120, 20));
        platforms.add(new Platform(120, 120, 120, 20));

        // ===== OBSTÁCULOS =====

        obstacles.add(new Obstacle(150, 520, 40, 20, 100, 250));

        obstacles.add(new Obstacle(350, 520, 40, 20, 300, 450));

        obstacles.add(new Obstacle(550, 520, 40, 20, 500, 700));

        // ===== META =====

        goal = new Goal(140, 60, 40, 60);
    }

    public ArrayList<Platform> getPlatforms() {
        return platforms;
    }

    public ArrayList<Obstacle> getObstacles() {
        return obstacles;
    }

    public Goal getGoal() {
        return goal;
    }
}