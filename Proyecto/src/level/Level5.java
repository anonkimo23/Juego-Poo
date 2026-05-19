package level;

import java.util.ArrayList;

import objects.Platform;
import objects.Obstacle;
import objects.Goal;

public class Level5 {

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;

    private Goal goal;

    public Level5() {

        platforms = new ArrayList<>();
        obstacles = new ArrayList<>();

        // ===== PLATAFORMAS =====

        // suelo
        platforms.add(new Platform(0, 540, 800, 40));

        // subida vertical tipo torre
        platforms.add(new Platform(120, 470, 140, 20));

        platforms.add(new Platform(320, 400, 140, 20));

        platforms.add(new Platform(520, 330, 140, 20));

        platforms.add(new Platform(300, 250, 140, 20));

        platforms.add(new Platform(100, 170, 140, 20));

        platforms.add(new Platform(420, 100, 140, 20));

        // ===== OBSTÁCULOS =====

        // SOLO en el suelo
        obstacles.add(new Obstacle(150, 520, 40, 20, 100, 300));

        obstacles.add(new Obstacle(450, 520, 40, 20, 400, 700));

        // ===== META =====

        goal = new Goal(470, 40, 40, 60);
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