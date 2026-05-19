package level;

import java.util.ArrayList;

import objects.Platform;
import objects.Obstacle;
import objects.Goal;

public class Level4 {

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;

    private Goal goal;

    public Level4() {

        platforms = new ArrayList<>();
        obstacles = new ArrayList<>();

        // ===== PLATAFORMAS =====

        // suelo principal
        platforms.add(new Platform(0, 540, 800, 40));

        // camino en zig-zag
        platforms.add(new Platform(80, 430, 180, 20));

        platforms.add(new Platform(320, 360, 180, 20));

        platforms.add(new Platform(120, 270, 180, 20));

        platforms.add(new Platform(420, 180, 180, 20));

        // plataforma final
        platforms.add(new Platform(620, 100, 120, 20));

        // ===== OBSTÁCULOS =====

        // suelo
        obstacles.add(new Obstacle(150, 520, 40, 20, 100, 300));

        obstacles.add(new Obstacle(450, 520, 40, 20, 350, 650));

        // plataformas
        obstacles.add(new Obstacle(360, 340, 40, 20, 320, 500));

        obstacles.add(new Obstacle(180, 250, 40, 20, 120, 300));

        // ===== META =====

        goal = new Goal(660, 40, 40, 60);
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