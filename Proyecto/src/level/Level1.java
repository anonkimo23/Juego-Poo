package level;

import java.util.ArrayList;

import objects.Platform;
import objects.Obstacle;
import objects.Goal;

public class Level1 {

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;

    private Goal goal;

    public Level1() {

        platforms = new ArrayList<>();
        obstacles = new ArrayList<>();

        // ===== PLATAFORMAS =====

        // suelo principal
        platforms.add(new Platform(0, 480, 800, 40));

        // plataformas elevadas
        platforms.add(new Platform(200, 350, 120, 20));
        platforms.add(new Platform(400, 300, 120, 20));
        platforms.add(new Platform(600, 250, 120, 20));

        // ===== OBSTÁCULOS =====

        obstacles.add(new Obstacle(350, 460, 40, 20, 300, 500));

        obstacles.add(new Obstacle(550, 460, 40, 20, 500, 700));

        // ===== META =====

        goal = new Goal(740, 430, 40, 60);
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